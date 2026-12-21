// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class krl
extends acn
implements hbm {
    private int bu = -1;
    public SFGUID RZ = null;
    public mar kIH = null;

    krl() {
        super(24066);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final SFGUID aIA() {
        return this.RZ;
    }

    public final void gq(SFGUID sFGUID) {
        this.RZ = sFGUID;
    }

    public final mar cfm() {
        return this.kIH;
    }

    public final void a(mar mar2) {
        this.kIH = mar2;
    }
}

