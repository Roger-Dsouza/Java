public class Critter {
    private String name;


    Critter (String e){
        this.name=e;

    }

    public void poke(){
        System.out.println(name+" was poked.");
        System.out.println("Ouch");
    }

    public void eat(Critter prey){
        System.out.println(prey.name+" was eaten.");
    }
}
