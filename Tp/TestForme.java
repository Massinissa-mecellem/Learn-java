package Tp;

public class TestForme {
    public static void main(String[] args) {
        Forme f1 = new Cercle(8.35);
        Forme f2 = new Cercle(15.68);
        Forme f3 = new Rectangle(33.4, 25);

        System.out.println("Cercle 1 surface: "+f1.surface());
        System.out.println("Cercle 2 surface: "+f2.surface());
        System.out.println("Rectangle 3 surface: "+f3.surface());

        f1.Sedeplacer(5, 8);

        int resCercle = f1.Estplusgrand(f2);
        if (resCercle > 0) {
            System.out.println("Cercle 1 a un perimetre plus grand que Cercle 2.");
        } else if (resCercle < 0) {
            System.out.println("Cercle 1 a un perimetre plus petit que Cercle 2.");
        } else {
            System.out.println("Les deux cercles ont le meme perimetre.");
        }

        Forme[] form = {f1, f2, f3};

        for(int i=0; i< form.length; i++){
            
            System.out.println("La surface de la forme"+i+" est "+form[i].surface());
            System.out.println("La surface de la forme"+i+" est "+form[i].perimetre());
            
        }














        
    }
}
