// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class jxz
implements ndk {
    static final /* synthetic */ boolean awek;
    final /* synthetic */ jxu awel;

    jxz(jxu jxu2) {
        this.awel = jxu2;
    }

    @Override
    public final void observeEvent() {
        if (!awek && this.awel.awea == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.awel.awea.pcu();
        jyb jyb2 = (jyb)kup2.pop();
        jxu.aai((jxu)this.awel).anvb.mdh().bqe(!kup2.poo());
        this.awel.awea = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == jxu.awds) {
            this.awel.aaa(jyb2.aweo, (SFComponentInventory)jyb2.awep);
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
        awek = !jxu.class.desiredAssertionStatus();
    }
}

