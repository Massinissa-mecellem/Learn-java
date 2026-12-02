package Tp;


public class Paire {
    private int a;
    private int b;
    private  static int nbPaire = 0;

    public Paire(int a, int b){
        this.a = a;
        this.b = b;
        nbPaire++;

    }
    public int maximum(){
        if (a > b){
            return a;
        }
        return b;


    }

    public boolean divide(){
        if( b % a == 0){
            return true;
        }
        return false;
    }

    public int PGCD(){
        if (a == 0){
            return b;
        }
        if (b == 0){
            return a;
        }

        while(a!=b){
            if (a>b){
                a -=b;
            }else{
                b -= a;
            }

        }
        return a;
    }


    public int puissance(){
        int result = 1;
        for(int i=0; i<a; i++){
            result *= b;
        }
        return result;
    }

    public void getnbPair(){
        System.out.println("le nomber d object paire crée est: "+nbPaire);
    }

    




    
}
