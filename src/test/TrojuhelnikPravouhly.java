package test;

public class TrojuhelnikPravouhly extends Rohaty implements Comparable<Tvar>{
    double a;
    double b;

    public TrojuhelnikPravouhly(double a, double b){
        this.a = a;
        this.b = b;
        this.druh = "Pravouhly trojuhelnik";
    }

    public double obvod(){
        return a + b + Math.sqrt(a * a + b * b);
    }

    @Override
    public int compareTo(Tvar o) {
        double mujObvod = obvod();
        double obvodTohoDruheho = o.obvod();

        if (mujObvod > obvodTohoDruheho){
            return 1;
        } else if (mujObvod < obvodTohoDruheho){
            return -1;
        } else {
            return 0;
        }

    }
}
