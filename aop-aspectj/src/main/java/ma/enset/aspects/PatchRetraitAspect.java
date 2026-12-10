package ma.enset.aspects;

import ma.enset.metier.Compte;
import ma.enset.metier.IMetierBanque;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
public class PatchRetraitAspect {
    @Pointcut("execution(* ma.enset.metier.MetierBanqueImpl.retirer(..))")
    public void pc1() {
    }

    @Around(value = "pc1() && args(code, montant)", argNames = "proceedingJoinPoint,code,montant")
    public Object autourRetirer(ProceedingJoinPoint proceedingJoinPoint, Long code, double montant) throws Throwable {
        IMetierBanque metierBanque = (IMetierBanque) proceedingJoinPoint.getTarget();
        Compte compte = metierBanque.consulter(code);
        if (compte.getSolde() < montant) {
            throw new RuntimeException("Solde insuffisant");
        }
        return proceedingJoinPoint.proceed();
    }
}
