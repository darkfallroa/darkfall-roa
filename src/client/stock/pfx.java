// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class pfx
implements ItemListener {
    final /* synthetic */ pfv bzzz;

    pfx(pfv pfv2) {
        this.bzzz = pfv2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.bzzz.bzzx = false;
    }
}

