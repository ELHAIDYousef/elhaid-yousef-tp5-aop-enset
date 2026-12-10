package ma.enset.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
@Component
public class LogAspect {
    @Before("execution(* ma.enset.service..*.*(..))")
    public void log(JoinPoint joinPoint) {
        System.out.println("Depuis LogAspect : avant " + joinPoint.getSignature());
    }
}
