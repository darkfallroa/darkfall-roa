// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lhi
extends ebm
implements hbm {
    private int bu = -1;
    private String[] ljc = new String[0];
    private String ph = "";
    private int ks = 0;
    public int[] ljd;
    public int[] lje;
    public String[] ljf;
    public la[] ljg;
    public int ljh;
    public int[] lji = null;
    public int[] ljj = null;

    lhi() {
        super(10265);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public String[] clF() {
        return this.ljc;
    }

    public void F(String[] stringArray) {
        this.ljc = stringArray;
    }

    public int getLevel() {
        return this.ks;
    }

    public void setLevel(int n2) {
        this.ks = n2;
    }

    public String getVendorName() {
        return this.ph;
    }

    public void fM(String string) {
        this.ph = string;
    }
}

