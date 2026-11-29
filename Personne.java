package src;

public class Personne {

        public String name ;
        public int age ;
        public String fonctions ;

       
    // Constructeur avec paramètres
    public Personne(String nom, int age) {
        this.name = nom;
        this.age = age;
    }
    public void Infos_personne(){
        System.out.println("Votre nom est: "+this.name+" vous avez "+this.age+" ans");
    }

    public boolean Verifie_age(){
        return this.age >= 18;

    }
    
    public void Veillir(){
        age++;

    }




    }
    
        
    
    

