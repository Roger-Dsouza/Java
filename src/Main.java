//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("what are you world?");
        Critter c=new Critter("Cow");
        c.poke();

        Vector2D v=new Vector2D(1,2);
        System.out.println(v.show());
    }

    //Final prevents the change in value at all.
    //Methods can be chained to form an expression similiar to built-in numeric operations.
    //Referentially transparent: Substitution of any variable with the expression retains the same semantic.
    //Referentially opaqueness means the internal state can change through the program- performance or mutable domains?


}