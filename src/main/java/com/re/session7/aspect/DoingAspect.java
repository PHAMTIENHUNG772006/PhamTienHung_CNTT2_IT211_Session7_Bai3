package com.re.session7.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class DoingAspect {

    @Around("@annotation(com.re.session7.model.dto.RequiresOTP)")
    public Object verifyOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = null;

        if (args.length > 0 && args[args.length - 1] instanceof String) {
            otp = (String) args[args.length - 1];
        }

        if (otp == null || otp.isEmpty()) {
            throw new RuntimeException("OTP không được để trống!");
        }

        if (!"123456".equals(otp)) {
            throw new RuntimeException("Sai OTP!");
        }

        return joinPoint.proceed();
    }
}
