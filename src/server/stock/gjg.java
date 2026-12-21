// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class gjg
extends esw {
    protected final bdf nH;
    protected SFGUID hpH = null;

    public gjg(bdf bdf2) {
        assert (bdf2 != null);
        assert (bdf2.isInitialized());
        this.nH = bdf2;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.hpH != null) {
            this.xS();
            this.xT();
        }
    }

    public abstract void xQ();

    public abstract void xR();

    public abstract void xS();

    public abstract void xT();

    public abstract void f(mq var1);

    public abstract void g(mq var1);
}

