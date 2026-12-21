// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class emw
extends ena
implements ekp {
    private int lge = -1;
    private String hna = null;
    private SFGUID afpm = null;
    private SFGUID afpn = null;

    emw() {
        super(30209);
    }

    @Override
    public int hqo() {
        return this.lge;
    }

    @Override
    public void blt(int n) {
        this.lge = n;
    }

    public String ckl() {
        return this.hna;
    }

    public void ajo(String string) {
        this.hna = string;
    }

    public SFGUID kpi() {
        return this.afpm;
    }

    public void bgb(SFGUID sFGUID) {
        this.afpm = sFGUID;
    }

    public SFGUID kpj() {
        return this.afpn;
    }

    public void bgc(SFGUID sFGUID) {
        this.afpn = sFGUID;
    }
}

