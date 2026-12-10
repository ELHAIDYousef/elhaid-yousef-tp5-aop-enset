package ma.enset.util;

import java.util.Scanner;

/**
 *
 * @author Yousef ELHAID
 */
public class Clavier {
    // Un seul Scanner partagé sur System.in
    public static final Scanner SCANNER = new Scanner(System.in);

    private Clavier() {
    }
}
