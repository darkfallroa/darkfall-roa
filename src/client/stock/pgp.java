// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class pgp
implements ItemListener {
    final /* synthetic */ pfv caar;

    pgp(pfv pfv2) {
        this.caar = pfv2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.caar.bzzx = false;
    }
}

