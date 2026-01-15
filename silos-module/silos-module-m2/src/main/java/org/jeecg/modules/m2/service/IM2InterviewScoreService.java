package org.jeecg.modules.m2.service;

import dev.langchain4j.data.message.ChatMessage;
import org.jeecg.modules.m2.entity.openapi.OpenApiVLMMessage;

import java.util.List;
import java.util.Map;

public interface IM2InterviewScoreService {
    void score(String reportId, List<ChatMessage> chatMessageList, List<OpenApiVLMMessage> vlmMessageList, Map<String,Object> freemarkerData);
}
