// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ewu
extends ewy {
    private SFGUID esz = null;
    private SFGUID ablw = null;
    private int aghx = -1;

    ewu() {
        super(18691);
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public int ktk() {
        return this.aghx;
    }

    public void avd(int n) {
        this.aghx = n;
    }

    public SFGUID kle() {
        return this.ablw;
    }

    public void bgp(SFGUID sFGUID) {
        this.ablw = sFGUID;
    }
}

