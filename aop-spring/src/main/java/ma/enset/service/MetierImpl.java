package ma.enset.service;

import ma.enset.aspects.Log;
import ma.enset.aspects.SecuredByAspect;
import org.springframework.stereotype.Service;

/**
 *
 * @author Yousef ELHAID
 */
@Service
public class MetierImpl implements IMetier {
    @Log
    @SecuredByAspect(roles = {"USER", "ADMIN"})
    @Override
    public void process() {
        System.out.println("Traitement métier (process) ...");
    }

    @Log
    @SecuredByAspect(roles = {"ADMIN"})
    @Override
    public double compute() {
        double data = 78;
        System.out.println("Calcul métier (compute) et retour du résultat");
        return data;
    }
}
