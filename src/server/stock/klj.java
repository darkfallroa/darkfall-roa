// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class klj
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ juc kzG;

    klj(juc juc2) {
        this.kzG = juc2;
    }

    public void a(khh khh2) {
        if (!s && juc.a(this.kzG) == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!s && juc.d(this.kzG) == null) {
            throw new AssertionError();
        }
        if (juc.d(this.kzG) != khh2.cC()) {
            return;
        }
        if (khh2.dBy != juc.e((juc)this.kzG).fqV.Type) {
            return;
        }
        juc.f(this.kzG).clear();
        juc.a(this.kzG, SFManagerForCitybuilding$SESSIONSTATE.ITEMS);
        juc.c(this.kzG).aKM();
        juc.a(this.kzG, khh2.esv, khh2.esw, khh2.esx, khh2.esy);
    }

    static {
        s = !juc.class.desiredAssertionStatus();
    }
}

