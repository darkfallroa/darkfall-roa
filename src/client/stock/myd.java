// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class myd
implements ItemListener {
    final /* synthetic */ mxv bobw;

    myd(mxv mxv2) {
        this.bobw = mxv2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (itemEvent.getStateChange() == 1) {
            this.bobw.bnxs.ruz();
        }
    }
}

