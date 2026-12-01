package src;
public class Voiture {
    private String marque;
    private Moteur moteur;

    public Voiture(String marque, Moteur moteur){
        this.marque = marque;
        this.moteur = moteur;
    }


    public void demarer(){
        System.out.println("la voiture " +marque+" démare!");
        moteur.demarer();
    }

    public void afficher(){
        System.out.println("Voiture: "+marque);
        moteur.affiche();
    }

    public static void main(String[] args) {
        Moteur m = new Moteur("V10 atmosphérique", 515);
        Voiture v = new Voiture("BMX M5 E60", m);
        v.demarer();
        v.afficher();
    }

}



