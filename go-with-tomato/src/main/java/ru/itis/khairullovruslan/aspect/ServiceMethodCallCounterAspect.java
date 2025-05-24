package ru.itis.khairullovruslan.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Aspect
@Component
public class ServiceMethodCallCounterAspect {
    private final ConcurrentHashMap<String, AtomicLong> methodCallCounters = new ConcurrentHashMap<>();

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(RepositoryLoggingAspect.class);

    @Pointcut("within(@org.springframework.stereotype.Service *)")
    public void serviceLogging() {
    }

    @Around("serviceLogging()")
    public Object countMethodCalls(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String methodName = proceedingJoinPoint.getSignature().toShortString();
        AtomicLong counter = methodCallCounters.computeIfAbsent(methodName, k -> new AtomicLong(0));
        counter.incrementAndGet();
        log.info("Метод '{}' был вызван {} раз", methodName, counter.get());
        return proceedingJoinPoint.proceed();

    }

}
