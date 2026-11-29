package src;

public class CompteBancaire {
    private String titulaire;
    private double solde;

    public CompteBancaire(String titulaire, double solde){
        this.titulaire = titulaire;
        this.solde = (solde >= 0) ? solde : 0;

    }

    public double getSolde(){
        return solde;
    }

    public void deposer(double montant){
        if (montant > 0){
            this.solde += montant;
        }

    }

    public boolean retirer(double montant){
        if(montant > 0 && montant <= solde){
            solde -= montant;
            return true;


        }
        return false;
    }



    
}