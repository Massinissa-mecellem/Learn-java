package Tp;

import java.util.Scanner;

public class TestPair {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Paire paire_1 = new Paire(48, 60);
        Paire paire_2 = new Paire(24, 42);

        
        System.out.println(paire_2.maximum());
        System.out.println(paire_2.divide());
        System.out.println(paire_2.puissance());

        paire_1.getnbPair();

    }
    
}
