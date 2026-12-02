package Tp;

public abstract class Employer implements Comparable2 {
    protected  String nom;
    protected  String prenom;
    protected  double salaire_de_base;


     public Employer(){
        this.nom = nom;
        this.prenom = prenom;
        this.salaire_de_base = salaire_de_base;
    }


    public Employer(String nom, String prenom, double salaire_de_base){
        this.nom = nom;
        this.prenom = prenom;
        this.salaire_de_base = salaire_de_base;
    }

    


    public abstract double CalculeSalaire();


  




}
