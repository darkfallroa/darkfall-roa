// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.windowresponse.SFWindowResponse;

public class evr
extends SFWindowResponse {
    private SFGUID ab;
    private int boT;
    private int boU;

    public int Gn() {
        return this.boT;
    }

    public void gw(int n2) {
        this.boT = n2;
    }

    public int Go() {
        return this.boU;
    }

    public void gx(int n2) {
        this.boU = n2;
    }

    public SFGUID l() {
        return this.ab;
    }

    public void a(SFGUID sFGUID) {
        this.ab = sFGUID;
    }
}

