// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class klr
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ juc kzG;

    klr(juc juc2) {
        this.kzG = juc2;
    }

    public void a(eja eja2) {
        if (!s && juc.a(this.kzG) != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!s && eja2.cC() == null) {
            throw new AssertionError();
        }
        juc.a(this.kzG, eja2.cC());
        juc.b(this.kzG).clear();
        juc.a(this.kzG, SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES);
        juc.c(this.kzG).aKM();
        juc.a(this.kzG, eja2.foh);
    }

    static {
        s = !juc.class.desiredAssertionStatus();
    }
}

