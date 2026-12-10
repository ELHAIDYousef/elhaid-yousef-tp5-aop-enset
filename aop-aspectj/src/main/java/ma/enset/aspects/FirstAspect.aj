package ma.enset.aspects;

/**
 *
 * @author Yousef ELHAID
 */
public aspect FirstAspect {
    pointcut pc1(): execution(* ma.enset.test.Application.main(..));

    void around(): pc1() {
        System.out.println("Avant main (syntaxe AspectJ)");
        proceed();
        System.out.println("Après main (syntaxe AspectJ)");
    }
}
