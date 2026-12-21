// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cne
extends fil
implements hbm {
    private int bu = -1;
    public SFGUID kp;
    public gfp dNO;

    cne() {
        super(26114);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final SFGUID ahS() {
        return this.kp;
    }

    public final void eF(SFGUID sFGUID) {
        this.kp = sFGUID;
    }

    public final gfp ahT() {
        return this.dNO;
    }

    public final void a(gfp gfp2) {
        this.dNO = gfp2;
    }
}

