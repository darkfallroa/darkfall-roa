// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class brf {
    private final int mjy;
    private String amo = "Unnamed";
    private int goi = 0;
    private int goh = -1;

    public brf(int n, String string, int n2, int n3) {
        this.mjy = n;
        this.amo = string;
        this.goi = n2;
        this.goh = n3;
    }

    public int cav() {
        return this.mjy;
    }

    public String getName() {
        return this.amo;
    }

    public void setName(String string) {
        this.amo = string;
    }

    public int getScore() {
        return this.goi;
    }

    public void alx(int n) {
        this.goi = n;
    }

    public int cax() {
        return this.goh;
    }

    public void alw(int n) {
        this.goh = n;
    }
}

