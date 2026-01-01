package cn.learn.gppicturebackend.common;

import cn.learn.gppicturebackend.exception.ErrorCode;

/**
 * @ClassName ResultUtils
 * @Description TODO
 * @Author He Guoping
 * @Date 2025/12/31 23:51
 * @Version JDK17
 */
public class ResultUtils {
    /**
     * @Param data 数据
     * @Return cn.learn.gppicturebackend.common.BaseResponse<T>
     * @Description 返回成功的数据
     * @Author He Guoping
     * @Date 2026/1/1 11:38
     */
    public static <T> BaseResponse<T> success(T data) {
        return new BaseResponse<>(0, data, "successful");
    }
    /**
     * @Param errorCode 错误码
     * @Return cn.learn.gppicturebackend.common.BaseResponse<?>
     * @Description
     * @Author He Guoping
     * @Date 2026/1/1 11:39
     */
    public static BaseResponse<?> error(ErrorCode errorCode) {
        return new BaseResponse<>(errorCode);
    }
    /**
     * @Param code 错误码
     * @Param message 提示信息
     * @Return cn.learn.gppicturebackend.common.BaseResponse<?>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/1 11:39
     */
    public static BaseResponse<?> error(int code, String message) {
        return new BaseResponse<>(code, null, message);
    }
    /**
     * @Param errorCode 错误码
     * @Param message 提示信息
     * @Return cn.learn.gppicturebackend.common.BaseResponse<?>
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/1 11:40
     */
    public static BaseResponse<?> error(ErrorCode errorCode, String message) {
        return new BaseResponse<>(errorCode.getCode(), null, message);
    }
}
