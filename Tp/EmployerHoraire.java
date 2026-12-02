package Tp;

public class EmployerHoraire extends Employer {
    private double nombreHoraire;
    private double pourcentage;
    private double heursNormal;

    public EmployerHoraire(){
        super();
        this.nombreHoraire = (nombreHoraire >= 35) ? nombreHoraire : 1;
        this.pourcentage = pourcentage;
        this.heursNormal = heursNormal;
    }

    public EmployerHoraire(String nom, String prenom, double salaire_de_base, double nombreHoraire, double pourcentage, double heursNormal){
        super(nom, prenom, salaire_de_base);
        this.nombreHoraire = (nombreHoraire >= 35) ? nombreHoraire : 1;
        this.pourcentage = pourcentage;
        this.heursNormal = heursNormal;
    }



    
    public void setInfosSalaire(double heurs, double pour, double h){
        nombreHoraire = heurs;
        pourcentage = pour;
        heursNormal = h;

    }

    public void getSalaire(){
        System.out.println("Le salaire de l\'employer est: "+ salaire_de_base);
    }

    
    public double CalculeSalaire(){
        double tauxHoraires = salaire_de_base/heursNormal;
        double heursSup = heursNormal * tauxHoraires * (1 + pourcentage);
        return salaire_de_base + heursSup; 
    }

    @Override
    public String toString() {
        return "Nom : " + nom
            + "\nPrenom : " + prenom
            + "\nSalaire : " + salaire_de_base;
    }

    
    public int comparer(Comparable2 c){
        EmployerHoraire cEmployerHoraire = (EmployerHoraire)c;
        if (this.salaire_de_base < cEmployerHoraire.salaire_de_base){
            return -1;
        }else if (this.salaire_de_base > cEmployerHoraire.salaire_de_base){
            return 1;
        }else{
            return 0;
        }
    }
}
