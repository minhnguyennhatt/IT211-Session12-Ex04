package com.session12ex04.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* com.session12ex04.controller..*(..))")
    public void controllerMethods() {
    }

    @Pointcut("execution(* com.session12ex04.service..*(..))")
    public void serviceMethods() {
    }

    @Before("controllerMethods()")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        logger.info(
                "AOP @Before - Entering controller method: {} with args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs())
        );
    }

    @Around("controllerMethods()")
    public Object measureControllerExecutionTime(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        logger.info(
                "AOP @Around - Method {} executed in {} ms",
                proceedingJoinPoint.getSignature().getName(),
                duration
        );

        return result;
    }

    @AfterThrowing(
            pointcut = "serviceMethods()",
            throwing = "exception"
    )
    public void logAfterThrowingServiceMethod(JoinPoint joinPoint, Throwable exception) {
        logger.warn(
                "AOP @AfterThrowing - Exception in service method {}: {}",
                joinPoint.getSignature().getName(),
                exception.getMessage()
        );
    }
}
