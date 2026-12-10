package ma.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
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

    @Before("pc1()")
    public void beforeMain() {
        System.out.println("Avant main (syntaxe classe)");
    }

    @After("pc1()")
    public void afterMain() {
        System.out.println("Après main (syntaxe classe)");
    }
}
