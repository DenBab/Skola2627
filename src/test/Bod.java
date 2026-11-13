package test;

public class Bod extends Tvar{
    int x;
    int y;


    public Bod(int x, int y){
        this.x = x;
        this.y = y;
        this.druh = "bod";
    }

    public String toString(){
        return "Druh: " + druh + ", skupinu nema, protoze neni obly ani rohaty," + " koordinace: " + "[" + x + "," + y +"]";
    }
}
