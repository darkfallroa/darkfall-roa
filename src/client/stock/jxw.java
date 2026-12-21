// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class jxw
implements ndk {
    static final /* synthetic */ boolean awee;
    final /* synthetic */ jxu awef;

    jxw(jxu jxu2) {
        this.awef = jxu2;
    }

    @Override
    public void observeEvent() {
        if (!awee && this.awef.awea == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.awef.awea.pcu();
        jyb jyb2 = (jyb)kup2.pop();
        jxu.aac((jxu)this.awef).anvb.mdi().bqe(!kup2.poo());
        this.awef.awea = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == jxu.awds) {
            if (jyb2.aweo.ouu()) {
                jyb2.aweo.ous();
            }
            jxu.aad(this.awef).mfz().aac(jyb2.aweo.ngb());
        } else {
            SFComponentInventory sFComponentInventory;
            if (jyb2.aweo.ouu()) {
                jyb2.aweo.aad(jyb2.awep);
                jyb2.aweo.abk(jyb2.aweq);
            }
            if (jyb2.awep instanceof SFComponentInventory && (sFComponentInventory = (SFComponentInventory)jyb2.awep).ouu()) {
                sFComponentInventory.aqzq.mml();
            }
        }
    }

    static {
        awee = !jxu.class.desiredAssertionStatus();
    }
}

