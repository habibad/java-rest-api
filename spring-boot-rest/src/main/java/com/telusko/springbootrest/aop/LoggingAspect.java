package com.telusko.springbootrest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class LoggingAspect {

	public static final Logger LOGGER=LoggerFactory.getLogger(LoggingAspect.class);
	//return type, class-name.method name(arguments)

	@Before("execution(* com.telusko.springbootrest.service.JobService.updateJob(..))")
	public void logMethodCall(JoinPoint jp) {
		LOGGER.info("Method Called " + jp.getSignature().getName());
	}

	@After("execution(* com.telusko.springbootrest.service.JobService.updateJob(..))")
	public void aspectMethodCall(JoinPoint jp){
		LOGGER.info("after log method call" + jp.getSignature().getName());
	}

	@AfterReturning("execution(* com.telusko.springbootrest.service.JobService.updateJob(..))")
	public void aspectupdateReturnMethodCall(JoinPoint jp){
		LOGGER.info("after returning log method call" + jp.getSignature().getName());
	}
}
