package src;
public class Moteur {
    private String type;
    private int puissance;


    public Moteur(String type, int puissance){
        this.type = type;
        this.puissance = puissance;

    }

    public void demarer(){
        System.out.println("la moteur "+type+" de "+puissance+" ch démare!");

    }

    public void affiche(){
        System.out.println("Type: "+type);
        System.out.println("Puissance: "+puissance+" ch");
    }

   
}
