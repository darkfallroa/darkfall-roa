// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

class ial
implements ndk {
    final /* synthetic */ iak apjc;

    ial(iak iak2) {
        this.apjc = iak2;
    }

    @Override
    public void observeEvent() {
        if (this.apjc.lyt().anuw.otu()) {
            SFComponent sFComponent = this.apjc.lyt().anuw.otn();
            if (sFComponent instanceof ipi) {
                this.apjc.bbt(true);
            }
        } else {
            this.apjc.bbt(false);
            this.apjc.mui();
        }
    }
}

