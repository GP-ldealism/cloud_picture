package cn.learn.gppicturebackend.model.dto.user;

import cn.learn.gppicturebackend.common.PageRequest;
import lombok.*;

import java.io.Serializable;

/**
 * @ClassName UserQueryRequest
 * @Description TODO
 * @Author HeGuoping He
 * @Date 2026/1/24
 * @Version JDK17
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserQueryRequest extends PageRequest implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 账号
     */
    private String userAccount;

    /**
     * 简介
     */
    private String userProfile;

    /**
     * 用户角色：user/admin/ban
     */
    private String userRole;

    private static final long serialVersionUID = 1L;
}

