package ma.enset.aspects;

import ma.enset.service.SecurityContext;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
@Component
@Order(1)
public class AuthorizationAspect {
    @Around(value = "@annotation(securedByAspect)", argNames = "proceedingJoinPoint,securedByAspect")
    public Object secure(ProceedingJoinPoint proceedingJoinPoint, SecuredByAspect securedByAspect) throws Throwable {
        String[] roles = securedByAspect.roles();
        boolean authorized = false;
        for (String r : roles) {
            if (SecurityContext.hasRole(r)) {
                authorized = true;
                break;
            }
        }
        if (authorized) {
            return proceedingJoinPoint.proceed();
        }
        throw new RuntimeException("Non autorisé (403) : accès refusé à " + proceedingJoinPoint.getSignature());
    }
}
