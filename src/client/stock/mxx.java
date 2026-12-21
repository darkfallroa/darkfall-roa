// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class mxx
implements ItemListener {
    final /* synthetic */ mxv bobq;

    mxx(mxv mxv2) {
        this.bobq = mxv2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (itemEvent.getStateChange() != 1 || !this.bobq.bobi.getSelectedItem().equals("")) {
            // empty if block
        }
    }
}

