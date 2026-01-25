package cn.learn.gppicturebackend.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

/**
 * @ClassName UserRoleEnum
 * @Description 用户角色枚举
 * @Author He Guoping
 * @Date 2026/1/1 20:52
 * @Version JDK17
 */
@Getter
public enum UserRoleEnum {
    USER("用户", "user"),
    ADMIN("管理员", "admin");
    private final String text;
    private final String value;
    UserRoleEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }
    /**
     * @Param value 查找值
     * @Return cn.learn.gppicturebackend.model.enums.UserRoleEnum
     * @Description 获取枚举值
     * @Author He Guoping
     * @Date 2026/1/1 20:56
     */
    public static UserRoleEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (UserRoleEnum userRoleEnum : UserRoleEnum.values()) {
            if (userRoleEnum.value.equals(value)) {
                return userRoleEnum;
            }
        }
        return null;
    }
}
