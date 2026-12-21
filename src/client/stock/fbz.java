// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fbz
extends fbh
implements ekp {
    private int nhn = -1;
    private SFGUID aglw = null;
    private int max = -1;
    private SFGUID esz = null;
    private String fjk = null;
    private int agqi = 0;

    fbz() {
        super(13838);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public int kvg() {
        return this.max;
    }

    public void clj(int n) {
        this.max = n;
    }

    public SFGUID ktz() {
        return this.aglw;
    }

    public void bgq(SFGUID sFGUID) {
        this.aglw = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public int kvh() {
        return this.agqi;
    }

    public void clk(int n) {
        this.agqi = n;
    }
}

