// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class ddw
implements ItemListener {
    final /* synthetic */ kzz eoQ;

    ddw(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        kzz.a(this.eoQ, false);
    }
}

