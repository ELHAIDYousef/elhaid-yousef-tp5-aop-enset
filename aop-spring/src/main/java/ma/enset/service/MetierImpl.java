package ma.enset.service;

import ma.enset.aspects.Log;
import org.springframework.stereotype.Service;

/**
 *
 * @author Yousef ELHAID
 */
@Service
public class MetierImpl implements IMetier {
    @Log
    @Override
    public void process() {
        System.out.println("Traitement métier (process) ...");
    }

    @Log
    @Override
    public double compute() {
        double data = 78;
        System.out.println("Calcul métier (compute) et retour du résultat");
        return data;
    }
}
