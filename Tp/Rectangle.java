package Tp;

public class Rectangle extends Forme {
    private double largeur;
    private double longueur;

    public Rectangle(double largeur, double longueur){
        this.largeur = largeur;
        this.longueur = longueur;
    }

    public double surface(){
        return largeur * longueur;

    }
    public double perimetre(){
        return (largeur + longueur) * 2;

    }

    @Override 
    public int Estplusgrand(Comparable autre ){
        Rectangle autRectangle = (Rectangle)autre;
        if(this.perimetre() < autRectangle.perimetre() ){
            return -1;

        }else if (this.perimetre() > autRectangle.perimetre()){
            return 1;

        }else{
            return 0;
        }

    } 






}