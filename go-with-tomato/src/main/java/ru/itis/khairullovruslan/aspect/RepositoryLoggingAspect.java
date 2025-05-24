package ru.itis.khairullovruslan.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.stream.Collectors;

@Aspect
@Component
public class RepositoryLoggingAspect {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(RepositoryLoggingAspect.class);

    @Pointcut("within(@org.springframework.stereotype.Repository *) || target(org.springframework.data.jpa.repository.JpaRepository) ")
    public void repositoryLogging() {
    }

    @Around("repositoryLogging()")
    public Object aroundCallAt(ProceedingJoinPoint proceedingJoinPoint) {
        String methodName = proceedingJoinPoint.getSignature().getName();
        String methodParams = Arrays.stream(proceedingJoinPoint.getArgs()).map(arg ->
                arg != null ? arg.toString() : "null").collect(Collectors.joining(", "));
        log.info("called a method - {} with parameters - {}", methodName, methodParams);
        try {
            long before = System.nanoTime();
            Object retVal = proceedingJoinPoint.proceed();
            long after = System.nanoTime();
            log.info("method - {} with parameters - {} returned {} - {} ns",
                    methodName, methodParams, retVal != null ? retVal.toString() : "null", after - before);
            return retVal;

        } catch (Throwable e) {
            log.error("an exception was thrown while executing a method - {} with parameters -{}", methodName, methodParams);
            throw new RuntimeException(e);
        }

    }
}