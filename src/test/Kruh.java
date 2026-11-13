package test;

public class Kruh extends Obly implements Comparable<Tvar>{
    double polomer;

    public Kruh(double polomer){
        this.polomer = polomer;
        this.druh = "Kruh";
    }

    public double obvod(){
        return polomer*2* 3.14;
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
