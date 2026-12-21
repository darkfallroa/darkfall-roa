// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class lfg
extends jad {
    protected SFGUID aYz = null;
    protected boolean V = false;

    lfg() {
    }

    public void a(lfg lfg2) {
        this.aYz = lfg2.aYz;
        this.V = lfg2.V;
        super.e(lfg2);
    }

    public SFGUID bTz() {
        return this.aYz;
    }

    public void lo(SFGUID sFGUID) {
        this.aYz = sFGUID;
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }
}

