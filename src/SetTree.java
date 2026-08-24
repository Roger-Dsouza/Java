import java.util.Collections;
import java.util.LinkedList;

public class SetTree extends Set {

// Somewhat similar in structure to this kind of binary tree in Haskell:
//    data Tree = Node Integer Tree Tree
//              | Empty

// Should enforce an order, but does not have to automatically balance the tree

    private boolean empty;
    private Integer value;
    SetTree l;
    SetTree r;

    SetTree() {
        this.empty = true;
    }

    SetTree(Integer val) {
        this.value = val;
        this.l = new SetTree();
        this.r = new SetTree();
        this.empty = false;
    }

    SetTree(Integer val, SetTree left, SetTree right) {
        this.value = val;
        this.l = left;
        this.r = right;
        this.empty = false;
    }

    public String toString() {
        return "SetTree inorder traversal [" + this.toStringRec() + "]";
    }

    private String toStringRec() {
        if (this.isEmpty()) return "";

        return l.toStringRec() + value.toString() + ", " + r.toStringRec();
    }

    public int numInverts(){
        return 1;
    }
    public Integer getValue() {
        return value;
    }

    // If a value is inserted, make sure the tree has left and right branches
    public SetTree setValue(Integer x) {
        this.value = x;
        if (this.l == null) this.l = new SetTree();
        if (this.r == null) this.r = new SetTree();
        this.empty = false;
        return this;
    }



    public boolean isEmpty() {
        return empty;
    }

    // ---------------------------------------------------------
    //         Your code goes under here
    // ---------------------------------------------------------

    private SetTree insertTree(SetTree tree,Integer x){
        if (tree.isEmpty()) tree=tree.setValue(x);
        else{
            int value=tree.getValue();
            if (value>=x) insertTree(tree.r,x);
            else insertTree(tree.l,x);
        }

        System.out.println(this.toString());
        return tree;
    }

    public SetTree insert(Integer x) {
        return insertTree(this,x);


    }

    private boolean search(SetTree t,Integer x){
        if (t.isEmpty()) return false;
        else{
            if (x.equals(t.value)) return true;
            else{
                if (x>t.value){
                    if (t.l!=null) return search(t.l,x);
                    else return false;
                }else{
                    if (t.r!=null) return search(t.r,x);
                    else return false;
                }
            }

        }
    }

    public boolean member(Integer x) {
        return search(this,x);
    }

}

