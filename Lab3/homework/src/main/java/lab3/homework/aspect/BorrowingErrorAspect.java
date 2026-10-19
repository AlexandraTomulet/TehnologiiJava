
package lab3.homework.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(0)
public class BorrowingErrorAspect {

    @Around("execution(* lab3.homework.service.BorrowingService.borrowBook(..))")
    public Object logErrors(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            return joinPoint.proceed();
        } catch (Exception e) {
            System.out.println("[ERROR] Operation: "
                    + joinPoint.getSignature().getName()
                    + ", Message: " + e.getMessage());

            throw e;
        }
    }
}
