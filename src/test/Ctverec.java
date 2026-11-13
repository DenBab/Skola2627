package test;

public class Ctverec extends Rohaty{
    double strana;

    public Ctverec(double strana){
        this.druh = "ctverec";
        this.strana = strana;
    }

    public double obvod(){
        return 4*strana;
    }
}
