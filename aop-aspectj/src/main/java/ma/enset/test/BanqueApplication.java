package ma.enset.test;

import ma.enset.metier.Compte;
import ma.enset.metier.IMetierBanque;
import ma.enset.metier.MetierBanqueImpl;
import ma.enset.util.Clavier;

import java.util.Scanner;

/**
 *
 * @author Yousef ELHAID
 */
public class BanqueApplication {
    public static void main(String[] args) {
        new BanqueApplication().start();
    }

    public void start() {
        Scanner sc = Clavier.SCANNER;
        System.out.println("Démarrage de l'application");
        System.out.print("Code du compte : ");
        Long code = Long.parseLong(sc.next());
        System.out.print("Solde initial du compte : ");
        double solde = Double.parseDouble(sc.next());
        IMetierBanque metier = new MetierBanqueImpl();
        metier.addCompte(new Compte(code, solde));
        while (true) {
            System.out.print("Type d'opération (v = versement, r = retrait, quitter) : ");
            if (!sc.hasNext()) {
                break;
            }
            String type = sc.next();
            if (type.equals("quitter")) {
                break;
            }
            if (!type.equals("v") && !type.equals("r")) {
                System.out.println("Opération inconnue : " + type);
                continue;
            }
            try {
                System.out.print("Montant : ");
                double montant = Double.parseDouble(sc.next());
                if (type.equals("v")) {
                    metier.verser(code, montant);
                } else {
                    metier.retirer(code, montant);
                }
                System.out.println("État du compte : " + metier.consulter(code));
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Fin de l'application");
    }
}
