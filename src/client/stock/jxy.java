// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class jxy
implements ndk {
    static final /* synthetic */ boolean awei;
    final /* synthetic */ jxu awej;

    jxy(jxu jxu2) {
        this.awej = jxu2;
    }

    @Override
    public final void observeEvent() {
        if (!awei && this.awej.awea == null) {
            throw new AssertionError();
        }
        kup kup2 = (kup)this.awej.awea.pcu();
        jyb jyb2 = (jyb)kup2.pop();
        jxu.aag((jxu)this.awej).anvb.mdg().bqe(!kup2.poo());
        this.awej.awea = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == jxu.awds) {
            if (jyb2.aweo.ouu()) {
                jyb2.aweo.ous();
            }
            jxu.aah(this.awej).mfz().aaa(jyb2.aweo.ngb(), true);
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
        awei = !jxu.class.desiredAssertionStatus();
    }
}

