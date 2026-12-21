// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class kva
implements ItemListener {
    final /* synthetic */ jsg bjX;

    kva(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        jsg.b(this.bjX).setText(jsg.a(this.bjX));
    }
}

