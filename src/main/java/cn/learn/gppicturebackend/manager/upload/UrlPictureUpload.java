package cn.learn.gppicturebackend.manager.upload;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.*;
import cn.learn.gppicturebackend.exception.BusinessException;
import cn.learn.gppicturebackend.exception.ErrorCode;
import cn.learn.gppicturebackend.exception.ThrowUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.net.*;
import java.util.Arrays;
import java.util.List;

/**
 * @ClassName UrlPictureUpload
 * @Description URL图片上传
 * @Author HeGuoping He
 * @Date 2026/1/26
 * @Version JDK17
 */
@Slf4j
@Service
public class UrlPictureUpload extends PictureUploadTemplate {
    @Override
    protected void validPicture(Object inputSource) {
        String fileUrl = (String) inputSource;
        ThrowUtils.throwIf(StrUtil.isBlank(fileUrl), ErrorCode.PARAMS_ERROR, "文件地址不能为空");
        // todo ... 跟之前的校验逻辑保持一致
        try {
            // 1. 验证 URL 格式
            new URL(fileUrl); // 验证是否是合法的 URL
        } catch (MalformedURLException e) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "文件地址格式不正确");
        }

        // 2. 校验 URL 协议
        ThrowUtils.throwIf(!(fileUrl.startsWith("http://") || fileUrl.startsWith("https://")),
                ErrorCode.PARAMS_ERROR, "仅支持 HTTP 或 HTTPS 协议的文件地址");

        // 3. 发送 HEAD 请求以验证文件是否存在
        HttpResponse response = null;
        try {
            response = HttpUtil.createRequest(Method.HEAD, fileUrl).execute();
            // 未正常返回，无需执行其他判断
            if (response.getStatus() != HttpStatus.HTTP_OK) {
                return;
            }
            // 4. 校验文件类型
            String contentType = response.header("Content-Type");
            if (StrUtil.isNotBlank(contentType)) {
                // 允许的图片类型
                final List<String> ALLOW_CONTENT_TYPES = Arrays.asList("image/jpeg", "image/jpg", "image/png", "image/webp");
                ThrowUtils.throwIf(!ALLOW_CONTENT_TYPES.contains(contentType.toLowerCase()),
                        ErrorCode.PARAMS_ERROR, "文件类型错误");
            }
            // 5. todo 校验文件大小
            String contentLengthStr = response.header("Content-Length");
            if (StrUtil.isNotBlank(contentLengthStr)) {
                try {
                    long contentLength = Long.parseLong(contentLengthStr);
                    final long TWO_MB = 10 * 1024 * 1024L; // 限制文件大小为 10MB
                    ThrowUtils.throwIf(contentLength > TWO_MB, ErrorCode.PARAMS_ERROR, "文件大小不能超过 10M");
                } catch (NumberFormatException e) {
                    throw new BusinessException(ErrorCode.PARAMS_ERROR, "文件大小格式错误");
                }
            }
        } finally {
            if (response != null) {
                response.close();
            }
        }

    }


    @Override
    protected String getOriginFilename(Object inputSource) {
        String fileUrl = (String) inputSource;
        // 从 URL 中提取文件名
        log.debug("getOriginFilename: fileUrl " + fileUrl);
        log.debug("getOriginFilename: FileUtil.mainName(fileUrl) " + FileUtil.mainName(fileUrl));
        return FileUtil.mainName(fileUrl);
    }

    @Override
    protected void processFile(Object inputSource, File file) throws Exception {
        String fileUrl = (String) inputSource;
       // 下载文件到临时目录
        HttpUtil.downloadFile(fileUrl, file);
        }

//    @Override
//    protected void processFile(Object inputSource, File file) throws Exception {
//        String fileUrl = (String) inputSource;
//
//        try {
//            log.info("开始下载文件，URL: {}, 保存到: {}", fileUrl, file.getAbsolutePath());
//
//            // 下载文件到临时目录
//            HttpUtil.downloadFile(fileUrl, file);
//
//            log.info("文件下载完成，大小: {} bytes", file.length());
//
//        } catch (HttpException e) {
//            log.error("HTTP异常下载文件失败，URL: {}, 状态码:", fileUrl, e);
//            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "文件下载失败，HTTP状态码: ");
//
//        } catch (Exception e) {
//            log.error("未知异常下载文件失败，URL: {}", fileUrl, e);
//            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "文件下载失败");
//        }
//    }

}

