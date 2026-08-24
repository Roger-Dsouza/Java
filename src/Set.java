import java.util.*;

public abstract class Set {

    public Set insertAll(Iterable<Integer> xs) {
        for (Integer x : xs) {
            insert(x);
        }
        return this;
    }

    abstract public int numInverts();
    abstract public Set insert(Integer t);
    abstract public boolean member(Integer t);
}