package com.example.bai5.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
public class SystemFailureMonitorAspect {

    private static final Logger log = LoggerFactory.getLogger(SystemFailureMonitorAspect.class);

    @AfterThrowing(
            pointcut = "execution(* com.example.bai5.service.OrderService.*(..))",
            throwing = "exception"
    )
    public void logOrderServiceFailure(JoinPoint joinPoint, Throwable exception) {
        try {
            MDC.put("requestId", UUID.randomUUID().toString());
            log.error(
                    "System failure at {} with errorCode={}",
                    joinPoint.getSignature().toShortString(),
                    exception.getClass().getSimpleName(),
                    exception
            );
        } finally {
            MDC.clear();
        }
    }
}
