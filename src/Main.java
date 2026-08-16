//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("what are you world?");
        Critter c=new Critter("Cow");
        c.poke();

        //Should be the same.
        Vector2D v=new Vector2D(1,2);
        System.out.println(v.show());
        System.out.println(v.scale(2).show());
        System.out.println(v.show());


        IntBox hirogen=new IntBox(11000);
        System.out.println(hirogen.show());
        System.out.println(hirogen.add(-11000).show());
        System.out.println(hirogen.show());


        Triangle.makeTriangle(2);


    }

    //Final prevents the change in value at all.
    //Methods can be chained to form an expression similiar to built-in numeric operations.
    //Referentially transparent: Substitution of any variable with the expression retains the same semantic.
    //Referentially opaqueness means the internal state can change through the program- performance or mutable domains?


}