public class Triangle {
    int a;
    int b;
    int c;

    Triangle(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
    }


    String TriangleType(){
        if (a==b && b==c){
            return "Equilateral";
        }else if (a==b || a==c || b==c) {
            return "Isoceles";
        }

        if (a+b==c || a+c==b || b+c==a){
            return "Flat";
        }else if (a+b<c || a+c<b || b+c<a){
            return "Impossible";
        }else if (a*a+b*b==c || b*b+c*c==a*a || a*a+c*c==b*b){
            return "Pythagorean";
        }

        return "Scalene";
    }


    String show(){
        return this.TriangleType()+"-"+this.a+","+this.b+","+this.c;
    }
    static void makeTriangle(int n){
        for (int a=1;a<=n;a++){
            for (int b=1;b<=n;b++){
                for (int c=1;c<=n;c++){
                    Triangle t=new Triangle(a,b,c);
                    System.out.println(t.show());
                }
            }
        }

    }
}

