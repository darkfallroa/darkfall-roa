// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class kuw
implements ItemListener {
    final /* synthetic */ jsg bjX;

    kuw(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (jsg.h(this.bjX).isSelected()) {
            jsg.i(this.bjX).setEnabled(true);
            jsg.i(this.bjX).setEditable(true);
        } else {
            jsg.i(this.bjX).setEnabled(false);
            jsg.i(this.bjX).setEditable(false);
        }
    }
}

