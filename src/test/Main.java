package test;

public class Main {
    public static void main(String[] args) {

        Tvar[] tvary = new Tvar[6];
        tvary[1] = new Ctverec(23);
        tvary[2] = new TrojuhelnikPravouhly(4, 5);
        tvary[3] = new Kruh(7);
        tvary[4] = new Bod(2,5);
        tvary[5] = new Bod(24,13);


        for (int i = 1; i <= 5; i++) {
            System.out.println(tvary[i].toString());
        }

    }
}