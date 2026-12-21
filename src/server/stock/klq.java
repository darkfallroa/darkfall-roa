// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class klq
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ juc kzG;

    klq(juc juc2) {
        this.kzG = juc2;
    }

    public void a(lhu lhu2) {
        if (!s && !kax.bz(lhu2)) {
            throw new AssertionError();
        }
        if (juc.a(this.kzG) == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            return;
        }
        if (!s && juc.d(this.kzG) == null) {
            throw new AssertionError();
        }
        juc.a(this.kzG, SFManagerForCitybuilding$SESSIONSTATE.INACTIVE);
        juc.c(this.kzG).aKM();
        juc.a(this.kzG, null);
    }

    static {
        s = !juc.class.desiredAssertionStatus();
    }
}

