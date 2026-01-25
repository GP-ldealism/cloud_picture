package cn.learn.gppicturebackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName UserRegisterRequest
 * @Description TODO
 * @Author He Guoping
 * @Date 2026/1/1 20:58
 * @Version JDK17
 */
@Data
public class UserRegisterRequest implements Serializable {
    private static final long serialVersionUID = -3211559260381238082L;
    /**
     * 账号
     */
    private String userAccount;
    /**
     * 密码
     */
    private String userPassword;
    /**
     * 确认密码
     */
    private String checkPassword;
}
