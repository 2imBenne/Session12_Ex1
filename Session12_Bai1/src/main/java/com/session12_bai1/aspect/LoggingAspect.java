package com.session12_bai1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    // Bước 1: @Before - áp dụng cho tất cả method trong controller, log ra: tên method được gọi + danh sách tham số đầu vào.
    @Before("execution(* com.session12_bai1.controller.BookController.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("[@Before] Method called in Controller: " + methodName + ", Arguments: " + Arrays.toString(args));
    }

    // Bước 2: @AfterReturning - áp dụng cho tất cả method trong service, log ra: tên method + kết quả trả về.
    @AfterReturning(pointcut = "execution(* com.session12_bai1.service.BookService.*(..))", returning = "result")
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[@AfterReturning] Method finished in Service: " + methodName + ", Result: " + result);
    }

    // Bước 3: @Around - áp dụng cho tất cả method trong controller, đo thời gian thực thi (ms) và log ra console.
    @Around("execution(* com.session12_bai1.controller.BookController.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        
        Object proceed = joinPoint.proceed();
        
        long executionTime = System.currentTimeMillis() - start;
        System.out.println("[@Around] Method " + joinPoint.getSignature().getName() + " executed in " + executionTime + " ms");
        
        return proceed;
    }
}
