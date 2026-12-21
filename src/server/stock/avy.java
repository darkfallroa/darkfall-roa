// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class avy
extends cmn
implements hbm {
    private int bu = -1;
    public SFGUID blE;
    public jvb blF;

    avy() {
        super(25858);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final SFGUID FH() {
        return this.blE;
    }

    public final void ca(SFGUID sFGUID) {
        this.blE = sFGUID;
    }

    public final jvb FI() {
        return this.blF;
    }

    public final void a(jvb jvb2) {
        this.blF = jvb2;
    }
}

