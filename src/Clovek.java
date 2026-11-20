import java.util.Arrays;

public class Clovek implements Comparable<Clovek> {

    private String jmeno;
    private String prijmeni;
    private int salary;

    public Clovek (String jmeno, String prijmeni){
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
    }

    public int getSalary(){
        return 40000;
    }



    @Override
    public String toString(){
        return "Clovek{" +
                "jmeno='" + jmeno + '\'' +
                ", prijmeni'" + prijmeni + '\'' +
                ", plat=" + getSalary() +
                "}";
    }

    public static void main(String[] args) {


        Clovek[] lide = {
        new Clovek("Bob", "Michalovsky"),
        new intern("Adam", "Michalovsky"),
        new Clovek("Pavel", "Chalupa"),
        new Manager("Michal", "Brink", lide)
        };

        Arrays.sort(lide);

        for (int i = 0; i < lide.length; i++) {
            System.out.println(lide[i]);
        }

    }

    @Override
    public int compareTo(Clovek o) {
        int porovnani= prijmeni.compareTo(o.prijmeni);

        if(porovnani == 0){
            porovnani = jmeno.compareTo(o.jmeno);
        }

        return porovnani;
    }
}
