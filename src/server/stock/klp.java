// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

class klp
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ juc kzG;

    klp(juc juc2) {
        this.kzG = juc2;
    }

    public void a(diw diw2) {
        if (!s && !kax.bz(diw2)) {
            throw new AssertionError();
        }
        if (!s && juc.a(this.kzG) == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!s && juc.d(this.kzG) == null) {
            throw new AssertionError();
        }
        if (juc.d(this.kzG) != diw2.cC()) {
            return;
        }
        if (diw2.dBy != juc.e((juc)this.kzG).fqV.Type) {
            return;
        }
        juc.a(this.kzG, diw2.esv, diw2.esw, diw2.esx, diw2.esy);
    }

    static {
        s = !juc.class.desiredAssertionStatus();
    }
}

