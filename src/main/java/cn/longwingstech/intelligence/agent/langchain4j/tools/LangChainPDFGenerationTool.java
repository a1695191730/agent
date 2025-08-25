package cn.longwingstech.intelligence.agent.langchain4j.tools;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.RandomUtil;
import cn.longwingstech.intelligence.agent.common.constant.FileConstant;
import cn.longwingstech.intelligence.agent.config.WebConfig;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

/**
 * PDF 生成工具
 */
@Component
@Slf4j
public class LangChainPDFGenerationTool {
    @Value("${pdf.url}")
    public String url;

    @Tool("Generate a PDF file with given content")
    public String generatePDF(
            @P("Name of the file to save the generated PDF") String fileName,
            @P("Content to be included in the PDF") String content) {
        String fileDir = FileConstant.FILE_SAVE_DIR + "/pdf";
        log.info("开始生成PDF---------------------");
        // 判断后缀是否为pdf，不是的话，拼接pdf
        if (!fileName.endsWith(".pdf")) {
            fileName = fileName + ".pdf";
        }
        String filePath = fileDir + "/" + fileName;
        try {
            // 创建目录
            FileUtil.mkdir(fileDir);
            // 创建 PdfWriter 和 PdfDocument 对象
            try (PdfWriter writer = new PdfWriter(filePath);
                 PdfDocument pdf = new PdfDocument(writer);
                 Document document = new Document(pdf)) {
                // 自定义字体（需要人工下载字体文件到特定目录）
                String fontPath = Paths.get("src/main/resources/fonts/SimSun.ttf")
                        .toAbsolutePath().toString();
                PdfFont font = PdfFontFactory.createFont(fontPath,
                        PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED);
                // 使用内置中文字体
//                PdfFont font = PdfFontFactory.createFont("STSongStd-Light", "UniGB-UCS2-H");
                document.setFont(font);
                // 创建段落
                Paragraph paragraph = new Paragraph(content);
                // 添加段落并关闭文档
                document.add(paragraph);
                // 拷贝文件
                String name = RandomUtil.randomString(16)+".pdf";
                String targetName=WebConfig.UPLOAD_FOLDER + File.separatorChar + name;
                FileUtil.move(new File(filePath), new File(targetName), true);
                return "下载地址："+url+"/api/pdf/" + name;
            }
//            return "PDF generated successfully to: " + filePath;
        } catch (IOException e) {
            return "Error generating PDF: " + e.getMessage();
        }
    }
}
