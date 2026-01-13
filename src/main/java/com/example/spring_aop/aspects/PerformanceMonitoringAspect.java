package com.example.spring_aop.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceMonitoringAspect {

    private static final Logger LOGGER= LoggerFactory.getLogger(PerformanceMonitoringAspect.class);

    @Around("execution(* com.example.spring_aop.service.JobService.*(..))")
    public Object getCrudTiming(ProceedingJoinPoint pjp) throws Throwable{
        long startTime= System.currentTimeMillis();
        Object obj =pjp.proceed();
        long endTime=System.currentTimeMillis();
        long duration = endTime-startTime;
        LOGGER.info("time taken for the {} method is: {} ms",pjp.getSignature().toString(),duration);
        return obj;

    }
}
