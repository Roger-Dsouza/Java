public class Vector2D {
    double x;
    double y;

    Vector2D (double x,double y){
        this.x=x;
        this.y=y;
    }

    Vector2D add (Vector2D v){
        return new Vector2D(this.x+v.x,this.y+v.y);
    }

    Vector2D scale(double f){
        return new Vector2D(this.x*f,this.y*f);
    }

    double distance(Vector2D v){
        double x_comp=v.x-this.x;
        double y_comp=v.y-this.y;

        return Math.sqrt(x_comp*x_comp+y_comp*y_comp);
    }

    String show(){
        return "("+this.x+","+this.y+")";
    }







}
