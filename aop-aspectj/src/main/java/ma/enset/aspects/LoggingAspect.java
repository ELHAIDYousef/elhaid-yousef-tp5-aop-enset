package ma.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.DeclarePrecedence;
import org.aspectj.lang.annotation.Pointcut;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
@DeclarePrecedence("ma.enset.aspects.LoggingAspect, ma.enset.aspects.PatchRetraitAspect")
public class LoggingAspect {
    Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    public LoggingAspect() {
        try {
            FileHandler handler = new FileHandler("log.xml");
            handler.setEncoding("UTF-8");
            logger.addHandler(handler);
            // Les logs vont uniquement dans log.xml
            logger.setUseParentHandlers(false);
            // Fermeture du fichier à l'arrêt : le XML se termine par </log>
            Runtime.getRuntime().addShutdownHook(new Thread(handler::close));
        } catch (IOException e) {
            throw new IllegalStateException("Impossible d'ouvrir le fichier de log", e);
        }
    }

    @Pointcut("execution(* ma.enset.metier.MetierBanqueImpl.*(..))")
    public void pc1() {
    }

    @Around("pc1()")
    public Object autour(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long t1 = System.currentTimeMillis();
        logger.info("Avant l'exécution de la méthode " + proceedingJoinPoint.getSignature());
        try {
            return proceedingJoinPoint.proceed();
        } catch (Throwable e) {
            logger.warning("Exception dans " + proceedingJoinPoint.getSignature() + " : " + e.getMessage());
            throw e;
        } finally {
            long t2 = System.currentTimeMillis();
            logger.info("Après l'exécution de la méthode " + proceedingJoinPoint.getSignature());
            logger.info("Durée d'exécution : " + (t2 - t1) + " ms");
        }
    }
}
