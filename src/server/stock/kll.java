// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class kll
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ juc kzG;

    kll(juc juc2) {
        this.kzG = juc2;
    }

    public void a(jfn jfn2) {
        if (!s && !kax.bz(jfn2)) {
            throw new AssertionError();
        }
        if (!s && juc.a(this.kzG) == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!s && juc.d(this.kzG) == null) {
            throw new AssertionError();
        }
        juc.a(this.kzG, jfn2.foh);
    }

    static {
        s = !juc.class.desiredAssertionStatus();
    }
}

