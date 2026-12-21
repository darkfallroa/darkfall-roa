// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class rdt
implements ndk {
    final /* synthetic */ jxu cluc;

    rdt(jxu jxu2) {
        this.cluc = jxu2;
    }

    @Override
    public final void observeEvent() {
        if (this.cluc.awea == null) {
            return;
        }
        kup kup2 = (kup)this.cluc.awea.pcu();
        jyb jyb2 = (jyb)kup2.pop();
        this.cluc.awea = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == jxu.awds) {
            this.cluc.aaa(jyb2.aweo, (SFComponentInventory)jyb2.awep);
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

