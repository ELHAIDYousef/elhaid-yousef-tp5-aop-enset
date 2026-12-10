package ma.enset;

import ma.enset.service.IMetier;
import ma.enset.service.SecurityContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import java.util.Arrays;

/**
 *
 * @author Yousef ELHAID
 */
@ComponentScan(value = {"ma.enset.service", "ma.enset.aspects"})
@EnableAspectJAutoProxy
public class Application {
    public static void main(String[] args) {
        String utilisateur = args.length > 0 ? args[0] : "root";
        String motDePasse = args.length > 1 ? args[1] : "1234";
        String[] roles = args.length > 2 ? Arrays.copyOfRange(args, 2, args.length) : new String[]{"USER", "ADMIN"};
        System.out.println("Utilisateur : " + utilisateur + " | Rôles : " + Arrays.toString(roles));
        try {
            SecurityContext.authenticate(utilisateur, motDePasse, roles);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return;
        }
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Application.class)) {
            IMetier metier = context.getBean(IMetier.class);
            System.out.println("Classe de l'objet injecté : " + metier.getClass().getName());
            try {
                metier.process();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            try {
                System.out.println("Résultat de compute() : " + metier.compute());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
