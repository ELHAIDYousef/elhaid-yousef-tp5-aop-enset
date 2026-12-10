package ma.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.DeclarePrecedence;
import org.aspectj.lang.annotation.Pointcut;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
@DeclarePrecedence("ma.enset.aspects.SecondAspect, ma.enset.aspects.FirstAspect")
public class SecondAspect {
    @Pointcut("execution(* ma.enset.test.Application.main(..))")
    public void pc1() {
    }

    @Around("pc1()")
    public void aroundMain(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        System.out.println("Avant main (syntaxe classe)");
        proceedingJoinPoint.proceed();
        System.out.println("Après main (syntaxe classe)");
    }
}
