// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class v
extends jad {
    public boolean V = false;
    public boolean aa = false;
    public SFGUID ab = null;

    v() {
        this.cd(512);
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public boolean k() {
        return this.aa;
    }

    public void c(boolean bl2) {
        this.aa = bl2;
    }

    public SFGUID l() {
        return this.ab;
    }

    public void a(SFGUID sFGUID) {
        this.ab = sFGUID;
    }
}

