package com.ToDoApp.Annotation;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

//Logic of Time monitor annotation

@Aspect
@Component
public class TimeMonitorAspect {

    @Around("@annotation(TimeMonitor)")
    public void logType(ProceedingJoinPoint joinPoint){
        long start = System.currentTimeMillis();

        try{
            //execute the join point
            joinPoint.proceed();
        } catch (Throwable e) {
            System.out.println("Something went wrong");
        } finally {
            long end = System.currentTimeMillis();
            System.out.println("Total time of execution:- "+(end-start));
        }

    }

}
