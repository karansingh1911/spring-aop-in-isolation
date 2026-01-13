package com.example.spring_aop.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Aspect // 1.aspect
@Component
public class LoggingAspect {

    //2.pointcut expression format- pointCut is where to apply the advice
    //@AdviceType("execution(RETURN_TYPE PACKAGE.CLASS.METHOD(PARAMS)) && args(ARG_BINDINGS) &&@annotation(ANNOTATION)&&within(PACKAGE)")

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // 3.Advice type
    @Before("execution(* com.example.spring_aop.service.JobService.getJobs(..))")
    public void BeforeGetJob(JoinPoint jp) {
        LOGGER.info("Logger method called{}",jp.getSignature());
    }

    @After("execution(* com.example.spring_aop.service.JobService.getJobs(..))")
    public void AfterGetJob(JoinPoint jp) {
        LOGGER.info("after method has done the work with name {}",jp.getSignature());
    }
    @AfterReturning("execution(* com.example.spring_aop.service.JobService.getJobs(..))")
    public void AfterReturnGetJob(JoinPoint jp) {
        LOGGER.info("after returning the aspect afterReturing is called on the method{}",jp.getSignature());
    }
    @AfterThrowing("execution(* com.example.spring_aop.service.JobService.getJobs(..))")
    public void AfterErrorInMethod(JoinPoint jp) {
        LOGGER.info("Error is thrown when method called and ran with name {}",jp.getSignature());
    }

}
