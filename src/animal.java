//A simple class.
public class animal {
    String name;
    int health;
    int power;
    String sound;

    void heal(){
        this.health+=10;
    }
    void sound(){
        System.out.println(this.sound);
    }
    void rest(){
        this.power+=10;
    }


}

