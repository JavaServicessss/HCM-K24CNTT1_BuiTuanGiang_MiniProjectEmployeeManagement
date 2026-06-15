package com.ss13.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    /*
     * BEFORE
     */
    @Before("execution(* com.ss13.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {

        log.info(
                "Calling method: {}",
                joinPoint.getSignature().getName()
        );
    }

    /*
     * AFTER RETURNING
     */
    @AfterReturning(
            pointcut = "execution(* com.ss13.service.*.*(..))",
            returning = "result"
    )
    public void logAfterReturning(Object result) {

        log.info(
                "Service returned: {}",
                result
        );
    }

    /*
     * AROUND
     */
    @Around("execution(* com.ss13.controller.*.*(..))")
    public Object logExecutionTime(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        log.info(
                "Method {} executed in {} ms",
                joinPoint.getSignature().getName(),
                (end - start)
        );

        return result;
    }
}
