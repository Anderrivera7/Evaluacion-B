package com.example.saborgourmet.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditoriaAspect {
    @AfterReturning(pointcut = "execution(* com.example.saborgourmet.service..*(..))")
    public void audit(JoinPoint jp) {
        String m = jp.getSignature().toShortString();
        System.out.println("AUDIT:" + m);
    }
}
