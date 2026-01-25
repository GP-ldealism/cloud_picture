package cn.learn.gppicturebackend.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @ClassName AuthCheck
 * @Description TODO
 * @Author Guoping He
 * @Date 2026/1/24
 * @Version JDK17
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface AuthCheck {
    /**
     * @Description TODO
     * @Author He Guoping
     * @Date 2026/1/24 23:14
     */
    String mustRole() default "";
}
