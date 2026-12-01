package src;
import java.lang.Math;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /* 
        int number = (int)(Math.random() * 100) + 1;

        System.err.println("Esseyez de deviné le nombre entre (0-100):");
        int essaie = sc.nextInt();
        int cpt = 1;

        while(essaie != number ){
            if (essaie > number){
                System.out.println("Votre essaie et trop grand");
            }else{
                System.out.println("Votre essaie et trop petit");
            }

            System.out.println("Réesseyez:");
            essaie = sc.nextInt();
            cpt++;

        }
        System.err.println("Trouvé! c\'est le nombre " + essaie +" avec le nombre de tentative suivant: "+cpt);

        Index collIndex = new Index();
        collIndex.indexCollection();;
        

        CompteBancaire compte = new CompteBancaire("Massinissa", 1000);
        compte.deposer(2500);
        System.out.println(compte.getSolde());
        boolean eRetirer = compte.retirer(200);
        if(eRetirer){
            System.out.println("Vous avez retirer "+compte.getSolde()+" $ de votre compte bancaire.");
        }else{
            System.out.println("Votre solde est insuffisant!");
        }
        */

        

        sc.close();


    }
}