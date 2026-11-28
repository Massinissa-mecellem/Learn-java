package src;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Locale;

public class Index {


    public void Ajout_de_note(double[] tab, Scanner sc){        
        for (int i=0; i< tab.length; i++){
            System.out.println("Saisisez une note: ");
            tab[i] = sc.nextDouble();
        }

    }
    public double[] Calcule_Stats(double[] tab){
        double somme = 0;
        double min = tab[0];
        double max = tab[0];
        for(int j=0; j< tab.length; j++){
            somme += tab[j];
            if (tab[j]> max){
                max = tab[j];
            }
             if (tab[j] < min){
                min = tab[j];
            }
        }
        return new double[]{somme, max, min};

    }


    public void indexCollection(){
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.println("Donnez une taille au tableau: ");
        int taille = sc.nextInt();

        while (taille <= 0) {
            System.out.println("Veuillez entrer un nombre supérieur à 0 :");
            taille = sc.nextInt();
        }
        double[] notes = new double[taille];
        Ajout_de_note(notes, sc);
        System.out.println("Notes saisies : " + Arrays.toString(notes));

        

        double[] stats = Calcule_Stats(notes);
        double somme = stats[0];
        double min = stats[1];
        double max = stats[2];
        double moyenne = somme / taille;

        System.out.println("la moyenne: "+ moyenne);
        System.out.println("la note minimal: "+ min);
        System.out.println("la note maximal: "+ max);
        sc.close();

    }
}
