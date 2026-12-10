package ma.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
@Component
public class LogAspect {
    private final Logger logger = Logger.getLogger(LogAspect.class.getName());

    @Around("execution(* ma.enset.service..*.*(..))")
    public Object log(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long t1 = System.currentTimeMillis();
        logger.info("Avant " + proceedingJoinPoint.getSignature());
        Object result = proceedingJoinPoint.proceed();
        logger.info("Après " + proceedingJoinPoint.getSignature());
        long t2 = System.currentTimeMillis();
        logger.info("Durée d'exécution : " + (t2 - t1) + " ms");
        return result;
    }
}
