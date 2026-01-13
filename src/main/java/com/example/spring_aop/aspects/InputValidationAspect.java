package com.example.spring_aop.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class InputValidationAspect {
    public static final Logger LOGGER= LoggerFactory.getLogger(InputValidationAspect.class);
    @Around("execution(* com.example.spring_aop.service.JobService.getJob(int)) && args(jobId)")
    public Object validateUserInputAndUpdate(ProceedingJoinPoint pjp,int jobId) throws Throwable{

    if(jobId<=0){
        LOGGER.warn("The value provided: {} is negative value hence updating it and calling the method: {} back ",jobId,pjp.getSignature().toShortString());
        jobId=-jobId;
        LOGGER.info("updated value for jobId is; {}",jobId);
    }
    Object obj= pjp.proceed(new Object[]{jobId});

        return obj;
    }
}
