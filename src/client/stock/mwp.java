// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class mwp
extends mwr
implements ItemListener {
    public dyo bnwg = null;

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        this.bnwj = !this.bnwj;
    }
}

