package ma.enset;

import ma.enset.service.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 *
 * @author Yousef ELHAID
 */
@ComponentScan(value = {"ma.enset.service", "ma.enset.aspects"})
@EnableAspectJAutoProxy
public class Application {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Application.class)) {
            IMetier metier = context.getBean(IMetier.class);
            System.out.println("Classe de l'objet injecté : " + metier.getClass().getName());
            metier.process();
            System.out.println("Résultat de compute() : " + metier.compute());
        }
    }
}
