package org.jeecg.modules.m2.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.extractor.WordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.jeecg.modules.m2.service.IM2DocumentExtractorService;
import org.springframework.stereotype.Service;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.kernel.pdf.canvas.parser.PdfTextExtractor;

import java.io.FileInputStream;
import java.io.IOException;

@Slf4j
@Service
public class M2DocumentExtractorServiceImpl implements IM2DocumentExtractorService {
    @Override
    public String extractDocument(String filePath) {
        String prefix = filePath.substring(filePath.lastIndexOf(".") + 1);
        if(prefix.equals("pdf")){
            try (PdfDocument pdfDoc = new PdfDocument(new PdfReader(filePath))) {
                StringBuilder extractedText = new StringBuilder();
                for (int i = 1; i <= pdfDoc.getNumberOfPages(); i++) {
                    extractedText.append(PdfTextExtractor.getTextFromPage(pdfDoc.getPage(i))).append("\n");
                }
                return extractedText.toString();
            } catch (IOException e) {
                log.error("提取PDF文档失败", e);
                return "";
            }
        } else if(prefix.equals("docx")){
            try (FileInputStream fis = new FileInputStream(filePath)) {
                // 创建 XWPFDocument 对象来表示 .docx 文档
                XWPFDocument document = new XWPFDocument(fis);
                StringBuilder content = new StringBuilder();
                // 遍历文档中的每个段落
                for (XWPFParagraph paragraph : document.getParagraphs()) {
                    // 遍历段落中的每个文本运行对象
                    for (XWPFRun run : paragraph.getRuns()) {
                        content.append(run.getText(0));
                    }
                    content.append("\n");
                }
                return content.toString();
            } catch (IOException e) {
                log.error("提取DOCX文档失败", e);
                return "";
            }
        } else if (prefix.equals("doc")){
            try (FileInputStream fis = new FileInputStream(filePath)) {
                // 创建 HWPFDocument 对象来表示 .doc 文档
                HWPFDocument document = new HWPFDocument(fis);
                // 创建 WordExtractor 对象用于提取文档内容
                WordExtractor extractor = new WordExtractor(document);
                // 获取文档的文本内容
                return extractor.getText();
            } catch (IOException e) {
                log.error("读取 .doc 文件失败：" + e.getMessage());
                return "";
            }
        } else {
            log.error("不支持的文件格式：" + prefix);
            return "";
        }

    }
}
