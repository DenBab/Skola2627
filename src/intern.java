public class intern extends Clovek{
    public intern(String jmeno, String prijmeni) {
        super(jmeno, prijmeni);
    }

    @Override
    public int getSalary(){
        return super.getSalary() / 2;
    }
}
