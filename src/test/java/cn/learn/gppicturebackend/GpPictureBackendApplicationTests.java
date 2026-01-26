package cn.learn.gppicturebackend;

import cn.hutool.core.date.DateUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.io.FileUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.util.Date;

@SpringBootTest(properties = {"spring.profiles.active=local"})
//@RunWith(SpringRunner.class)
@Slf4j
class GpPictureBackendApplicationTests {

    @Test
    public void contextLoads() {
    }

    @Test
    public void testFileDate() {
        log.debug("filename: " + String.format("%s_%s.", DateUtil.formatDate(new Date()), RandomUtil.randomString(16)));
        System.out.println("filename: " + String.format("%s_%s.", DateUtil.formatDate(new Date()), RandomUtil.randomString(16)));
    }

    @Test
    public void testHutoolDownload() {
        String fileUrl = "https://www.codefather.cn/logo.png";
        File tempFile = new File("test_logo.png");

        System.out.println("测试URL: " + fileUrl);
        System.out.println("保存到: " + tempFile.getAbsolutePath());

        try {
            long size = HttpUtil.downloadFile(fileUrl, tempFile);
            System.out.println("下载成功！大小: " + size + " bytes");
            System.out.println("文件存在: " + tempFile.exists());
            System.out.println("文件大小: " + tempFile.length() + " bytes");
        } catch (Exception e) {
            System.out.println("下载失败！");
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常信息: " + e.getMessage());
        }
    }

    // 快速测试修复是否有效
    @Test
    public void testWithFullHeaders() {
        String fileUrl = "https://www.codefather.cn/logo.png";
        File tempFile = new File("real_image.png");

        try {
            // 完整的浏览器请求头
            HttpRequest request = HttpRequest.get(fileUrl)
                    .header("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36 Edg/120.0.0.0")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7")
                    .header("Accept-Language", "zh-CN,zh;q=0.9,en;q=0.8,en-GB;q=0.7,en-US;q=0.6")
                    .header("Accept-Encoding", "gzip, deflate, br")
                    .header("Referer", "https://www.codefather.cn/")
                    .header("Connection", "keep-alive")
                    .header("Upgrade-Insecure-Requests", "1")
                    .header("Sec-Fetch-Dest", "image")
                    .header("Sec-Fetch-Mode", "no-cors")
                    .header("Sec-Fetch-Site", "same-origin")
                    .header("Cache-Control", "max-age=0")
                    .header("sec-ch-ua", "\"Not_A Brand\";v=\"8\", \"Chromium\";v=\"120\", \"Microsoft Edge\";v=\"120\"")
                    .header("sec-ch-ua-mobile", "?0")
                    .header("sec-ch-ua-platform", "\"Windows\"")
                    .cookie("_ga=GA1.1.1234567890.1234567890") // 如果有cookie
                    .timeout(15000);

            HttpResponse response = request.execute();
            System.out.println("状态码: " + response.getStatus());
            System.out.println("Content-Type: " + response.header("Content-Type"));

            byte[] bodyBytes = response.bodyBytes();
            System.out.println("下载大小: " + bodyBytes.length + " bytes");

            // 检查是否是图片
            if (bodyBytes.length > 0) {
                // PNG文件头检查
                if (bodyBytes.length >= 8) {
                    byte[] pngHeader = {(byte)0x89, 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A};
                    boolean isPng = true;
                    for (int i = 0; i < 8 && i < bodyBytes.length; i++) {
                        if (bodyBytes[i] != pngHeader[i]) {
                            isPng = false;
                            break;
                        }
                    }
                    System.out.println("是PNG图片: " + isPng);

                    // 如果不是PNG，看看是什么
                    if (!isPng) {
                        String content = new String(bodyBytes, 0, Math.min(200, bodyBytes.length), "UTF-8");
                        if (content.contains("<html") || content.contains("<!DOCTYPE")) {
                            System.out.println("⚠️ 下载的是HTML，不是图片！");
                            System.out.println("内容开头: " + content);
                        }
                    }
                }
            }

            // 保存文件
            FileUtil.writeBytes(bodyBytes, tempFile);
            System.out.println("保存到: " + tempFile.getAbsolutePath());

        } catch (Exception e) {
            System.out.println("错误: " + e.getMessage());
        }
    }

}
