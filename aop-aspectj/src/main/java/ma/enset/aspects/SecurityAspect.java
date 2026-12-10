package ma.enset.aspects;

import ma.enset.util.Clavier;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

import java.util.Scanner;

/**
 *
 * @author Yousef ELHAID
 */
@Aspect
public class SecurityAspect {
    @Pointcut("execution(* ma.enset.test.BanqueApplication.start(..))")
    public void startAppPointcut() {
    }

    @Around("startAppPointcut()")
    public void autourStart(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        Scanner scanner = Clavier.SCANNER;
        System.out.print("Nom d'utilisateur : ");
        String username = scanner.next();
        System.out.print("Mot de passe : ");
        String password = scanner.next();
        if ("root".equals(username) && "1234".equals(password)) {
            proceedingJoinPoint.proceed();
        } else {
            System.out.println("Accès refusé : nom d'utilisateur ou mot de passe incorrect");
        }
    }
}
