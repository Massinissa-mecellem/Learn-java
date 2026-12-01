package src;

public class Employer {

        public String nom ;
        public String prenom ;
        public int numero ;
        public  double salaire_de_base ;
        public static int nomberEmployer = 0;

       
    // Constructeur avec paramètres
    public Employer() {
        this.nom = nom;
        this.prenom = prenom;
        this.numero = numero;
        this.salaire_de_base = salaire_de_base;
        nomberEmployer ++;
    }

    public void getInfosEmployer(){
        System.out.println("Nom: "+nom);
        System.out.println("prenom: "+prenom);
        System.out.println("numero: "+numero);
        System.out.println("salaire: "+salaire_de_base);
    }

    // getters

    public void getName(){
        System.out.println("le nom de l\'employer: "+nom);

    }

    public void getPrenom(){
        System.out.println("le prénom de l\'employer: "+prenom);
        
    }
    
    public void getNum(){
        System.out.println("le numéro de l\'employer: "+numero);
        
    }
    
    public double getsalaire(){
        return salaire_de_base;
        
    }

    // setters

    public void setName(String n){
        nom = n;

    }

    public void setPrenom(String p){
        prenom = p;
        
    }
    
    public void setNum(int num){
        numero = num;

        
    }
    
    public void setsalaire(double salaire){
        salaire_de_base = salaire;
        
    }

    public static  int nbEmployer(){
        return nomberEmployer;

    }
    


    }
    
        
    
    

