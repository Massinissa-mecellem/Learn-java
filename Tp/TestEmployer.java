package Tp;

public class TestEmployer {
    public static void main(String[] args) {
        Employer[] employer = new Employer[3];

        employer[0] = new Comerciaux("Mecellem", "Massinissa", 150000, 80000);
        employer[1] = new Comerciaux("Mecellem", "Sofiane", 200000, 50000);
        employer[2] = new EmployerHoraire("Miss", "Samy", 150000, 35000, 0.4, 39);


        for(int i=0; i < employer.length -1; i++){
            for(int j=0; j < employer.length-1; j++){
                if(employer[j].salaire_de_base > employer[j+1].salaire_de_base){
                    Employer temp = employer[j];
                    employer[j] = employer[j+1];
                    employer[j+1] = temp;
                }
            }
        }

        int resComparable = employer[0].comparer(employer[2]);
        
            if(resComparable > 0){
                System.out.println("Le commerciale est plus riche que l\'employer");
            }else if (resComparable < 0){
                System.out.println("L\'employer est plus riche que le commerçant");
            }else{
                System.out.println("Ils sonr égaux");
            }

    

        for (int i=0; i< employer.length; i++){
            System.out.println("Les infos de l\'employer: "+i);
            System.out.println(employer[i].CalculeSalaire());
            System.out.println(employer[i].toString());

        }

    }
    
}
