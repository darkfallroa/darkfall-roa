// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mfd
extends mez {
    public static final int bjnl = 1;
    public static final int bjnm = 2;
    public static final int bjnn = 3;
    private int Type;
    private String bjno;
    private String iyr;
    private boolean bjnp = false;

    public boolean qwf() {
        return this.bjnp;
    }

    public void bjz(boolean bl) {
        this.bjnp = bl;
    }

    public mfd() {
        this.aft = 2;
    }

    public String qwg() {
        return this.bjno;
    }

    public void blq(String string) {
        this.bjno = string;
    }

    public String qwh() {
        return this.iyr;
    }

    public void blr(String string) {
        this.iyr = string;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }
}

