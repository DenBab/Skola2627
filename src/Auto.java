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
                new Auto("Mercades", 300,1.2),
                new Auto("Mclaren", 100,3),
                new Auto("Skoda", 202,3.2),
                new Auto("Tojono", 155,2)
        };

        int pozicNejm = najdiPoziciNejmensihoPodleRychlosti(auticka);

        vypis(auticka);

        vypisNejmensiPodleRychlosti(auticka, pozicNejm);


        for (int i = 0; i < auticka.length; i++) {
            int x = najdiPoziciNejmensihoPodleJmena(auticka, i);
            prohod(auticka, i, x);
        }

        vypis(auticka);



//        vypisNejmensiPodleJmena(auticka, pozicNejm);

//        vypis(auticka);
//
//        boolean potrebovalJsemNecoProhodit = true;
//
//        while (potrebovalJsemNecoProhodit){
//            System.out.println("cyklus");
//        }
//
//        prohod(auticka, 0, 1);
//
//        vypis(auticka);




    }

    private static int najdiPoziciNejmensihoPodleJmena(Auto[] auticka, int zacniZ) {
        int pozicNejm = zacniZ;
        for (int i = zacniZ; i < auticka.length; i++) {
            if (auticka[pozicNejm].jméno.compareTo(auticka[i].jméno) > 0){
                pozicNejm = i;
    }
}
        return pozicNejm;
    }

    private static void vypisNejmensiPodleJmena(Auto[] auticka, int pozicNejm) {
        System.out.println("Nejmensi podle jmena je " + auticka[pozicNejm].jméno + " a jeho pozice je " + (pozicNejm + 1));
    }

    private static void vypisNejmensiPodleRychlosti(Auto[] auticka, int pozicNejm) {
        System.out.println("Nejpomalejsi auto: " + auticka[pozicNejm].jméno + " na pozici " + (pozicNejm + 1));
    }

    private static int najdiPoziciNejmensihoPodleRychlosti(Auto[] auticka) {
        int pozicNejm = 0;
        int nejmensiRychlost = 9999;

        for (int i = 0; i < auticka.length; i++) {
            if (auticka[i].maxRychlost < nejmensiRychlost){
                nejmensiRychlost = auticka[i].maxRychlost;
                pozicNejm = i;
            }
        }
        return pozicNejm;
    }

    private static void prohod(Auto[] auticka, int x, int y) {

        Auto c;
        c = auticka[x];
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
        int porovnani= jméno.compareTo(o.jméno);

        if(porovnani == 0){
            porovnani = jméno.compareTo(o.jméno);
        }

        return porovnani;
    }
}


