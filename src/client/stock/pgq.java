// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class pgq
implements ItemListener {
    final /* synthetic */ pfv caas;

    pgq(pfv pfv2) {
        this.caas = pfv2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.caas.bzzx = false;
    }
}

