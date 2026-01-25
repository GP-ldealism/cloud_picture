package cn.learn.gppicturebackend.model.dto.user;

import lombok.Data;

import java.io.Serializable;

/**
 * @ClassName UserUpdateRequest
 * @Description 更新用户请求
 * @Author HeGuoping He
 * @Date 2026/1/24
 * @Version JDK17
 */
@Data
public class UserUpdateRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 简介
     */
    private String userProfile;

    /**
     * 用户角色：user/admin
     */
    private String userRole;

    private static final long serialVersionUID = 1L;
}

