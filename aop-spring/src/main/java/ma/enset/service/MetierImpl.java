package ma.enset.service;

import org.springframework.stereotype.Service;

/**
 *
 * @author Yousef ELHAID
 */
@Service
public class MetierImpl implements IMetier {
    @Override
    public void process() {
        System.out.println("Traitement métier (process) ...");
    }

    @Override
    public double compute() {
        double data = 78;
        System.out.println("Calcul métier (compute) et retour du résultat");
        return data;
    }
}
