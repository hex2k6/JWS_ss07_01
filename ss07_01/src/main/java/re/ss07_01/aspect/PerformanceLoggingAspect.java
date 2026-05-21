package re.ss07_01.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceLoggingAspect {

    @Around("execution(* re.ss07_01.service..*(..))")
    public Object measureExecutionTime(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();

        String methodName =
                joinPoint.getSignature().getName();

        System.out.println(
                "LOG: " + methodName
                        + " chạy trong "
                        + (endTime - startTime)
                        + " ms"
        );

        return result;
    }
}