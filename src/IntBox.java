public class IntBox {
    int x;

    IntBox (int x){
        this.x=x;
    }
//Copy structure: Creates a copy of an object.
    IntBox (IntBox a){
        this.x=a.x;
    }
    IntBox add(int v){
        this.x+=v;
        return this;
    }

    IntBox sub(int v){
        this.x-=v;
        return this;
    }
    IntBox mul(int v){
        this.x*=v;
        return this;
    }

    String show(){
        return "IntBox("+this.x+")";
    }




}
