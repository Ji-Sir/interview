package org.jeecg.modules.m2.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import dev.langchain4j.data.message.*;
import dev.langchain4j.model.StreamingResponseHandler;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import dev.langchain4j.model.output.Response;
import freemarker.template.Configuration;
import freemarker.template.Template;
import lombok.extern.slf4j.Slf4j;
import org.jeecg.modules.m2.entity.M2Interview;
import org.jeecg.modules.m2.entity.M2InterviewReport;
import org.jeecg.modules.m2.entity.openapi.OpenApiVLM;
import org.jeecg.modules.m2.entity.openapi.OpenApiVLMContent;
import org.jeecg.modules.m2.entity.openapi.OpenApiVLMMessage;
import org.jeecg.modules.m2.service.IM2InterviewReportService;
import org.jeecg.modules.m2.service.IM2InterviewScoreService;
import org.jeecg.modules.m2.service.IM2InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.view.freemarker.FreeMarkerConfigurer;

import java.io.StringWriter;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
@EnableAsync
public class M2InterviewScoreServiceImpl implements IM2InterviewScoreService {
    @Value("${silos.offline.llm.api.key}")
    private String offlineLlmApiKey;
    @Value("${silos.offline.llm.api.url}")
    private String offlineLlmApiUrl;
    @Value("${silos.offline.llm.api.model}")
    private String offlineLlmApiModel;
    @Value("${silos.offline.vlm.api.key}")
    private String offlineVlmApiKey;
    @Value("${silos.offline.vlm.api.url}")
    private String offlineVlmApiUrl;
    @Value("${silos.offline.vlm.api.model}")
    private String offlineVlmApiModel;

    @Autowired
    private FreeMarkerConfigurer freeMarkerConfigurer;

    @Autowired
    IM2InterviewService im2InterviewService;
    @Autowired
    IM2InterviewReportService im2InterviewReportService;

    @Override
    @Async
    public void score(String interviewId, List<ChatMessage> chatMessageList, List<OpenApiVLMMessage> vlmMessageList, Map<String,Object> freemarkerData) {
        if(chatMessageList.isEmpty() && vlmMessageList.isEmpty()){
            return;
        }
        OpenAiStreamingChatModel openAiChatModel = OpenAiStreamingChatModel.builder()
                .apiKey(offlineLlmApiKey)
                .baseUrl(offlineLlmApiUrl)
                .modelName(offlineLlmApiModel)
                .logRequests(true)
                .logResponses(true)
                .timeout(Duration.ofSeconds(60))
                .build();
        OpenAiChatModel openAiChatModelVlm = OpenAiChatModel.builder()
                .apiKey(offlineVlmApiKey)
                .baseUrl(offlineVlmApiUrl)
                .modelName(offlineVlmApiModel)
                .build();
        List<ChatMessage> chatList = new ArrayList<>();
        Configuration configuration = freeMarkerConfigurer.getConfiguration();
        String vlmPrompt = "";
        try {
            Template template = configuration.getTemplate("M2OfflineSystemPrompt.ftl");
            StringWriter stringWriter = new StringWriter();
            template.process(freemarkerData, stringWriter);
            String prompt = stringWriter.toString();
            chatList.add(new SystemMessage(prompt));
            Template vlmTemplate = configuration.getTemplate("M2OfflineVLMContentPrompt.ftl");
            StringWriter vlmStringWriter = new StringWriter();
            vlmTemplate.process(freemarkerData, vlmStringWriter);
            vlmPrompt = vlmStringWriter.toString();
        }catch (Exception e){
            log.error("Error: ",e);
            return;
        }
        StringBuilder prompt = new StringBuilder();
        for(int i = 0, j = 0; i < chatMessageList.size(); i++){
            ChatMessage chatMessage = chatMessageList.get(i);
            if(chatMessage instanceof AiMessage){
                prompt.append("面试官:").append(((AiMessage)chatMessage).text()).append("\n");
            } else if(chatMessage instanceof UserMessage){
                StringBuilder content = new StringBuilder();
                for(Content c : ((UserMessage)chatMessage).contents()){
                    if(c instanceof TextContent){
                        content.append(((TextContent)c).text());
                    }
                }
                prompt.append("求职者:").append(content.toString()).append("\n");
                if(j < vlmMessageList.size()) {
                    OpenApiVLMMessage vlmMessage = vlmMessageList.get(j++);
                    List<Content> contentList = new ArrayList<>();
                    contentList.add(new TextContent(vlmPrompt));
                    for (OpenApiVLMContent vlmContent : vlmMessage.getContent()) {
                        contentList.add(new ImageContent(vlmContent.getImage_url()));
                    }
                    AiMessage aiVlmMessage = openAiChatModelVlm.generate(new UserMessage(contentList)).content();
                    prompt.append("求职者视觉描述:").append(aiVlmMessage.text()).append("\n");
                }
            }
        }
        chatList.add(new UserMessage(prompt.toString()));
        openAiChatModel.generate(chatList, new StreamingResponseHandler<AiMessage>() {
            @Override
            public void onNext(String s) {
                // log.info("response: {}", s);
            }

            @Override
            public void onComplete(Response<AiMessage> response) {
                StreamingResponseHandler.super.onComplete(response);
                AiMessage aiMessage = response.content();
                //log.info("response: {}", aiMessage);
                QueryWrapper<M2InterviewReport> queryWrapper = new QueryWrapper<>();
                queryWrapper.eq("interview_id",interviewId);
                M2InterviewReport m2InterviewReport = im2InterviewReportService.getOne(queryWrapper);
                if(m2InterviewReport == null){
                    m2InterviewReport = new M2InterviewReport();
                    m2InterviewReport.setInterviewId(interviewId);
                }
                m2InterviewReport.setReportData(aiMessage.text());
                im2InterviewReportService.saveOrUpdate(m2InterviewReport);
                M2Interview m2Interview = im2InterviewService.getById(interviewId);
                m2Interview.setInterviewState("finished");
                im2InterviewService.updateById(m2Interview);
            }

            @Override
            public void onError(Throwable throwable) {

            }
        });
    }
}
