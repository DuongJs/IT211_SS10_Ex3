package com.example.b3.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {
    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* com.example.b3.service.InventoryService.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();
        Object result = null;
        try {
            result = joinPoint.proceed();
            return result;
        } catch (IllegalArgumentException e) {
            log.warn("Lỗi nghiệp vụ tại hàm {}: {}", methodName, e.getMessage());
            throw e;
        } catch (DataAccessException e) {
            log.error("Lỗi hệ thống tại hàm {}: {}", methodName, e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            // "Bất kỳ lỗi hệ thống hoặc xung đột dữ liệu nào liên quan đến Database (DataAccessException, LockTimeoutException)."
            log.error("Lỗi nội bộ tại hàm {}: {}", methodName, e.getMessage(), e);
            throw e;
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            } else {
                log.info("Hàm {} chạy mất {} ms.", methodName, executionTime);
            }
        }
    }
}
