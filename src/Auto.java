import java.util.Arrays;
public class Auto implements Comparable<Auto>{

    private String jméno;
    private int maxRychlost;
    private double spotreba;

    public Auto (String jméno, int maxRychlost, double spotreba){
        this.jméno = jméno;
        this.maxRychlost = maxRychlost;
        this.spotreba = spotreba;
    }

    public String toString(){
        return "Jmeno " + jméno + ", maximalni rychlost " + maxRychlost +"km/h"+ ", spotreba " + spotreba+" litru/km";
    }

    public static void main(String[] args) {
        Auto[] auticka = {
                new Auto("Fareri", 150,5),
                new Auto("Wolkswagen", 210,2),
                new Auto("Mercades", 300,1.2)
        };



        vypis(auticka);

        boolean potrebovalJsemNecoProhodit = true;

        while (potrebovalJsemNecoProhodit){
            System.out.println("cyklus");
            potrebovalJsemNecoProhodit
        }

        prohod(auticka, 0, 1);

        vypis(auticka);
    }

    private static void prohod(Auto[] auticka, int x, int y) {
        Auto c;
        c = auticka[0];
        auticka[x] = auticka[y];
        auticka[y] = c;
    }

    private static void vypis(Auto[] auticka) {
        for (int i = 0; i < auticka.length ; i++) {
            System.out.println(auticka[i]);
        }
    }

    @Override
    public int compareTo(Auto o) {
        if (this.maxRychlost > o.maxRychlost){
            return -1;
        } else if (this. maxRychlost < o.maxRychlost) {
            return 1;
        }

        return 0;
    }
}


