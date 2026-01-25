package cn.learn.gppicturebackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName UserLoginRequest
 * @Description TODO
 * @Author He Guoping
 * @Date 2026/1/1 22:31
 * @Version JDK17
 */
@Data
public class UserLoginRequest implements Serializable {
    private static final long serialVersionUID = 4191977567225111417L;
    /**
     * 账号
     */
    private String userAccount;

    /**
     * 密码
     */
    private String userPassword;
}


