package src;

public class Animal {
    protected String name;


    public Animal(String name){
        this.name = name;

    }
    public void faireBruits(){
        System.out.println(name+" fait du bruits!");
    }



    public static void main(String[] args) {
        Animal a = new Animal("Rex");
        Chiens chiens = new Chiens("Bob");
        Chat chat = new Chat("Oslo");

        a.faireBruits();
        chiens.faireBruits();
        chat.faireBruits();
    }
}
