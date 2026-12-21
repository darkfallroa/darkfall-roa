// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class jya
implements ndk {
    final /* synthetic */ jxu awen;

    jya(jxu jxu2) {
        this.awen = jxu2;
    }

    @Override
    public final void observeEvent() {
        if (this.awen.awea == null) {
            return;
        }
        kup kup2 = (kup)this.awen.awea.pcu();
        jyb jyb2 = (jyb)kup2.pop();
        this.awen.awea = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == jxu.awds) {
            if (jyb2.aweo.ouu()) {
                jyb2.aweo.ous();
            }
            jxu.aaj(this.awen).mfz().aaa(jyb2.aweo.ngb(), true);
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
}

