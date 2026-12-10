package ma.enset.aspects;

/**
 *
 * @author Yousef ELHAID
 */
public aspect FirstAspect {
    pointcut pc1(): execution(* ma.enset.test.Application.main(..));

    before(): pc1() {
        System.out.println("Avant main (syntaxe AspectJ)");
    }

    after(): pc1() {
        System.out.println("Après main (syntaxe AspectJ)");
    }
}
