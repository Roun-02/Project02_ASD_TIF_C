package model;

public class Prasyarat {
    private String kodePrasyarat;
    private String kodeMK;

    public Prasyarat(String kodePrasyarat, String kodeMK) {
        this.kodePrasyarat = kodePrasyarat;
        this.kodeMK = kodeMK;
    }

    public String getKodePrasyarat() {
        return kodePrasyarat;
    }

    public String getKodeMK() {
        return kodeMK;
    }
}

