package cn.learn.gppicturebackend.common;

import cn.learn.gppicturebackend.exception.ErrorCode;
import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName BaseResponse
 * @Description 统一响应数据类
 * @Author He Guoping
 * @Date 2025/12/31 23:48
 * @Version JDK17
 */
@Data
public class BaseResponse<T> implements Serializable {
    /**
     * 状态码
     */
    private int code;
    /**
     * 数据
     */
    private T data;
    /**
     * 提示信息
     */
    private String message;
    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }
    public BaseResponse(int code, T data) {
        this(code, data, "");
    }
    public BaseResponse(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage());
    }
}
