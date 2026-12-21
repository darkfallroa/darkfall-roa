// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hvc
extends fwc
implements hbm {
    private int bu = -1;
    public SFGUID bxP;
    public htk iBx;

    hvc() {
        super(24578);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final SFGUID IP() {
        return this.bxP;
    }

    public final void cF(SFGUID sFGUID) {
        this.bxP = sFGUID;
    }

    public final htk bya() {
        return this.iBx;
    }

    public final void a(htk htk2) {
        this.iBx = htk2;
    }
}

