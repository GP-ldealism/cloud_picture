package cn.learn.gppicturebackend.aop;

import cn.learn.gppicturebackend.annotation.AuthCheck;
import cn.learn.gppicturebackend.exception.BusinessException;
import cn.learn.gppicturebackend.exception.ErrorCode;
import cn.learn.gppicturebackend.model.entity.User;
import cn.learn.gppicturebackend.model.enums.UserRoleEnum;
import cn.learn.gppicturebackend.service.UserService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.mvc.condition.RequestConditionHolder;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * @ClassName AuthInterceptor
 * @Description TODO
 * @Author HeGuoping He
 * @Date 2026/1/24
 * @Version JDK17
 */
@Aspect
@Component
public class AuthInterceptor {
    @Resource
    private UserService userService;

    /**
     * @Param joinPoint 切点
     * @Param authCheck 权限校验注解
     * @Return java.lang.Object
     * @Description 执行拦截
     * @Author He Guoping
     * @Date 2026/1/24 23:19
     */
    @Around("@annotation(authCheck)")
    public Object doInterceptor(ProceedingJoinPoint joinPoint, AuthCheck authCheck) throws Throwable {
        String mustRole = authCheck.mustRole();
        RequestAttributes requestAttributes = RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
        User loginUser = userService.getLoginUser(request);
        UserRoleEnum mustRoleEnum = UserRoleEnum.getEnumByValue(mustRole);
        // 不需要权限  直接放行
        if (mustRoleEnum == null) {
            return joinPoint.proceed();
        }
        // 需要权限  才能通过
        UserRoleEnum userRoleEnum = UserRoleEnum.getEnumByValue(loginUser.getUserRole());
        if (userRoleEnum == null) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }
        // 要求管理员权限，但用户没有 拒绝
        if (UserRoleEnum.ADMIN.equals(mustRoleEnum) && !UserRoleEnum.ADMIN.equals(userRoleEnum)) {
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }
        // 通过权限校验
        return joinPoint.proceed();
    }
}
