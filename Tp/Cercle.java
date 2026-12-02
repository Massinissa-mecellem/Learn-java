package Tp;

public class Cercle extends Forme {
    private double rayon;

    public Cercle(double rayon){
        this.rayon = rayon;//(rayon > 0)? rayon : 0;
    }




    public void getRayon(){
        System.out.println("le rayon du cercle est: "+rayon);
    }

    public void setRayon(double r){
        rayon = r;
    }




    public double perimetre(){
        return 2* rayon * Math.PI;
    }

    public double surface(){
        return Math.PI * Math.pow(rayon, 2);
    }


    @Override 
    public int Estplusgrand(Comparable autre ){
        Cercle autCercle = (Cercle)autre;
        if(this.perimetre() < autCercle.perimetre() ){
            return -1;

        }else if (this.perimetre() > autCercle.perimetre()){
            return 1;

        }else{
            return 0;
        }


    }  

    
    
}
