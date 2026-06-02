package ra.homework.bai2ss16.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditLogAspect {

    @After("execution(* ra.homework.bai2ss16.controller.EmployeeController.getEmployees(..))")
    public void logEmployeeAccess(
            JoinPoint joinPoint
    ) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        String methodName = joinPoint.getSignature().getName();

        System.out.println(
                "[AUDIT LOG] Tài khoản '"
                        + username
                        + "' đã gọi hàm '"
                        + methodName
                        + "' vào lúc "
                        + LocalDateTime.now()
        );
    }
}