// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dlt
extends ebm
implements hbm {
    public static final int evm = 1;
    public static final int evn = 2;
    public static final int evo = 3;
    public static final int evp = 4;
    public static final int evq = 5;
    public static final int evr = 6;
    public static final int evs = 7;
    public static final int evt = 8;
    public static final int evu = 9;
    public static final int evv = 10;
    private int evw = -1;
    private int bu = -1;
    private String evx = "";
    private String evy = null;

    dlt() {
        super(10264);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int aqZ() {
        return this.evw;
    }

    public void ok(int n2) {
        this.evw = n2;
    }

    public String ara() {
        return this.evx;
    }

    public void gB(String string) {
        this.evx = string;
    }

    public String arb() {
        return this.evy;
    }

    public void gC(String string) {
        this.evy = string;
    }
}

