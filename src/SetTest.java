import java.util.Arrays;

public class SetTest {
    public static void main(String[] args) {

        Integer[] ys = {6,1,8,3,9,10,3,14,15,7,2};

        // Part 1
        Set xset = new SetArray().insertAll(Arrays.asList(ys));

        System.out.print("SetArray data (should be sorted): ");  System.out.println(xset.toString());
        System.out.print("member(3): ");  System.out.println(xset.member(3));
        System.out.print("member(2): ");  System.out.println(xset.member(2));
        System.out.print("member(42): "); System.out.println(xset.member(42));
        System.out.print("member(1): ");  System.out.println(xset.member(1));

        // Part 2
        Set tset = new SetTree().insertAll(Arrays.asList(ys));

        System.out.print("SetTree data (should be sorted): ");  System.out.println(tset.toString());
        System.out.print("member(3): ");  System.out.println(tset.member(3));
        System.out.print("member(2): ");  System.out.println(tset.member(2));
        System.out.print("member(42): "); System.out.println(tset.member(42));
        System.out.print("member(1): ");  System.out.println(tset.member(1));

        System.out.println("Number of inversions:"); System.out.println(xset.numInverts());
    }
}

