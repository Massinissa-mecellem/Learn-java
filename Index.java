package src;

import java.util.Locale;
import java.util.Scanner;

public class Index {

    public void somme(double[] nombre){
        double sum = 0;
        for (int i=0; i< nombre.length; i++){
            sum += nombre[i];
        }
        System.out.println("la somme des nombres du tableau est: "+sum );
    }

    public void factoriel(int n){
        int result = 1;
        for(int i =1; i<=n; i++){
            result *= i;
        }
        System.out.println("la factoriel de "+n+" est: " + result);
    }

    public void exposant(int n, int i){

        double resultat = Math.pow(n, i);
        System.out.println("l\'exposant de "+ n +" = " + resultat);

    }

    public static boolean estPremier(int n){
        if( n<=1 ){
            return false;
        }
        for(int i=2; i*i< n; i++){
            if (n % i == 0) {
                return false;
            }

        }
        return true;
        
    }

    public static void afficheTables(int n) {
        System.out.println("Affiché la table multiplication: ");
        for(int i=2; i <= 10; i++){
            System.out.println(n+ " x " + i +" = " + (n * i));
        }
        
    }




    public void indexCollection(){
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        boolean continuer = true;
        while (continuer) {
            System.out.println("Bienvenue dans le menu: ");
            System.out.println("veillez choisir l\'une des option suivante: ");
            System.out.println("\n 1. somme\n 2. Factoriel\n 3. numberPremier\n 4. AfficheTab\n 5. Puissance\n 6. Quitter le menu ");
            System.out.println("Entrer un chiffre entre 1 et 6: ");
            int menu = sc.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("Vous êtes dans la somme");
                    double [] tab = new double[5];
                    for(int i=0; i< tab.length; i++){
                        System.out.println("Veillez saisir les nombres a sommé: ");
                        tab[i] = sc.nextDouble();
                    }
                    somme(tab);
                    break;
                case 2:
                    System.out.println("Vous êtes dans le factoriel");
                    System.out.println("Entrez un nomber pour calculer son factoriel: ");
                    int numberFactoriel = sc.nextInt();
                    factoriel(numberFactoriel);
                    break;
                case 3:
                    System.out.println("Vous êtes dans les numberPremier");
                    System.out.println("Entrez un nomber pour voir si il est premier: ");
                    int numberPremier = sc.nextInt();
                    System.out.println(estPremier(numberPremier));
                    break;
                case 4:
                    System.out.println("Vous êtes dans les affiche_tableau");
                    System.out.println("Entrez le nomber a multiplié: ");
                    int numberMult = sc.nextInt();
                    afficheTables(numberMult);
                    break;
                case 5:
                    System.out.println("Vous êtes dans les puissances");
                    System.out.println("Entrez un nomber: ");
                    int number = sc.nextInt();
                    System.out.println("Entrez un exposant: ");
                    int Exposant = sc.nextInt();
                    exposant(number, Exposant);
                    break;
                case 6:
                    System.out.println("Vous avez quitté le menu.");
                    continuer = false;
                    break;
            
                default:
                    System.out.println("Choix invalide, veuillez entrer un numéro entre 1 et 6.");
                    break;
            }
            
        }
        sc.close();
        
        

    }
}
