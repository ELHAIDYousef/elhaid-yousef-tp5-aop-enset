package ma.enset.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

import java.util.logging.Logger;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
public class LoggingAspect {
    Logger logger = Logger.getLogger(LoggingAspect.class.getName());
    long t1, t2;

    @Pointcut("execution(* ma.enset.metier.MetierBanqueImpl.*(..))")
    public void pc1() {
    }

    @Before("pc1()")
    public void avant(JoinPoint joinPoint) {
        t1 = System.currentTimeMillis();
        logger.info("Avant l'exécution de la méthode " + joinPoint.getSignature());
    }

    @After("pc1()")
    public void apres(JoinPoint joinPoint) {
        logger.info("Après l'exécution de la méthode " + joinPoint.getSignature());
        t2 = System.currentTimeMillis();
        logger.info("Durée d'exécution : " + (t2 - t1) + " ms");
    }
}
