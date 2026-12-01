package src;
import java.util.Scanner;

public class TestEmployer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Employer[] employers = new Employer[5];

        for (int i=0; i < employers.length; i++){
            System.out.println("inserez l\'employer numéro "+i);
            employers[i] = new Employer();
            System.out.println("Nom: ");
            employers[i].setName(sc.nextLine());
            System.out.println("Prénom: ");
            employers[i].setPrenom(sc.nextLine());
            System.out.println("Numéro: ");
            employers[i].setNum(sc.nextInt());
            System.out.println("Salaire: ");
            employers[i].setsalaire(sc.nextDouble());
            sc.nextLine();

        }
        for (int i = 0; i < employers.length - 1; i++) {
            for (int j=0; j < employers.length -1; j++){
                if (employers[j].getsalaire() > employers[j+1].getsalaire()){
                    Employer temp = employers[j];
                    employers[j] = employers[j+1];
                    employers[j+1] = temp;
                }

                


            }
        }

        for (int i = 0; i < employers.length; i++) {
            System.out.println("Les infos de l\'employer numéro "+i);
            employers[i].getInfosEmployer();
            System.out.println("Le nombres des employer crée: "+ employers[i].nbEmployer());


        }

        sc.close();
        


        
    }
}
