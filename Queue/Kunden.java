package Queue;

public class Kunden {
    private int KK;
    private String name;

    public Kunden(int KK, String name) {
        this.KK = KK;
        this.name = name;
    }

    public int getKK() {
        return KK;
    }

    public String getName() {
        return name;
    }

    public String toString(){
        return "Kunden{KK=" + KK + ", name='" + name + "'}";
    }
}
