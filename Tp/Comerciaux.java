package Tp;
public class Comerciaux extends Employer {
    private double chiffre_daffaire;

    public Comerciaux(){
        super();
        this.chiffre_daffaire = chiffre_daffaire;

    }

    public Comerciaux(String nom, String prenom, double salaire_de_base, double chiffre_daffaire) {
        super(nom, prenom, salaire_de_base);
        this.chiffre_daffaire = chiffre_daffaire;
    }

    public void getSalaire(){
        System.out.println("Le salaire de l\'employer est: "+ salaire_de_base);
    }


    public void setInfosSalaire(double chiffre_af){
        chiffre_daffaire = chiffre_af;

    }

    public double CalculeSalaire(){
        return salaire_de_base + (chiffre_daffaire * 0.025);
    }

    @Override
    public String toString() {
        return "Nom : " + nom
            + "\nPrenom : " + prenom
            + "\nSalaire : " + salaire_de_base;
    }

    
    public int comparer(Comparable2 c){
        Comerciaux cComerciaux = (Comerciaux)c;
        if (this.salaire_de_base < cComerciaux.salaire_de_base){
            return -1;
        }else if (this.salaire_de_base > cComerciaux.salaire_de_base){
            return 1;
        }else{
            return 0;
        }
    }
}



