package cn.learn.gppicturebackend.constant;

/**
 * @ClassName UserConstant
 * @Description 用户常量
 * @Author He Guoping
 * @Date 2026/1/1 22:22
 * @Version JDK17
 */
public interface UserConstant {
    /**
     * 用户登录态键
     */
    String USER_LOGIN_STATE = "user_login_status";

    //  region 权限

    /**
     * 默认角色
     */
    String DEFAULT_ROLE = "user";

    /**
     * 管理员角色
     */
    String ADMIN_ROLE = "admin";
    /**
     * 加密SALT
     */
    String SALT = "picture";
}

