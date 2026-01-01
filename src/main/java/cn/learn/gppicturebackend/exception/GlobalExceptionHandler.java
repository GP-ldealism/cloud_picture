package cn.learn.gppicturebackend.exception;

import cn.learn.gppicturebackend.common.BaseResponse;
import cn.learn.gppicturebackend.common.ResultUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @ClassName GlobalExceptionHandler
 * @Description 全局异常处理器
 * @Author He Guoping
 * @Date 2026/1/1 11:44
 * @Version JDK17
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public BaseResponse<?> businessExceptionHandler(BusinessException e) {
        log.error("BusinessException ----------", e);
        return ResultUtils.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(RuntimeException.class)
    public BaseResponse<?> businessExceptionHandler(RuntimeException e) {
        log.error("RuntimeException  ----------", e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR);
    }

}
