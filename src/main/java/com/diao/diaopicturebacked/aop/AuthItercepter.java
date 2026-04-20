package com.diao.diaopicturebacked.aop;

import com.diao.diaopicturebacked.annotation.AuthCheck;
import com.diao.diaopicturebacked.exception.BusinessExcepion;
import com.diao.diaopicturebacked.exception.ErrorCode;
import com.diao.diaopicturebacked.exception.ThrowUtils;
import com.diao.diaopicturebacked.model.entitty.User;
import com.diao.diaopicturebacked.model.enums.UserRoleEnum;
import com.diao.diaopicturebacked.service.UserService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;


/**
 * @return
 */
@Aspect
@Component
public class AuthItercepter {


    @Resource
    private UserService userService;

    @Around("@annotation(authCheck)")
    public Object doInterceptor(ProceedingJoinPoint joinPoint, AuthCheck authCheck) throws Throwable {
        String mustRole = authCheck.mustRole();
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();

        User loginUser = userService.getLoginUser(request);
        UserRoleEnum mustRoleEnum = UserRoleEnum.getEunmByValue(mustRole);
        //不需要权限，放行
        if (mustRoleEnum == null) {
            return joinPoint.proceed();
        }
        UserRoleEnum userRoleEnum = UserRoleEnum.getEunmByValue(loginUser.getUserRole());
        //没有权限，拒绝
        if (userRoleEnum == null){
         throw new BusinessExcepion(ErrorCode.NO_AUTH_ERROR);
        }
        //必须有管理员的权限
        if (UserRoleEnum.ADMIN.equals(userRoleEnum) && !UserRoleEnum.ADMIN.equals(mustRoleEnum)){
            throw new BusinessExcepion(ErrorCode.NO_AUTH_ERROR);
        }
        //通过权限
        return joinPoint.proceed();
    }
}
