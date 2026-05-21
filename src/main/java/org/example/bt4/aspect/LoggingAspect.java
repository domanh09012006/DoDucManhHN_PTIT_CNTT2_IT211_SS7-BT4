package org.example.bt4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterThrowing(
            pointcut = "execution(* org.example.bt4.service.*.*(..))",
            throwing = "ex"
    )
    public void logServiceException(
            JoinPoint joinPoint,
            Exception ex
    ) {

        System.out.println("===== ERROR LOG =====");

        System.out.println(
                "Method lỗi: "
                        + joinPoint.getSignature().getName()
        );

        System.out.println(
                "Exception: "
                        + ex.getClass().getSimpleName()
        );

        System.out.println(
                "Message: "
                        + ex.getMessage()
        );

        System.out.println("=====================");
    }
}