// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class pfy
implements ItemListener {
    final /* synthetic */ pfv caaa;

    pfy(pfv pfv2) {
        this.caaa = pfv2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.caaa.bzzx = false;
    }
}

