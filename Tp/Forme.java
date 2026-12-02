package Tp;

public abstract class Forme implements Comparable{
    private double x ;
    private double y;
    public void Sedeplacer(double dx, double dy){
        this.x = dx;
        this.y = dy;
    }

    public abstract double surface();
    public abstract double perimetre();



    
}
