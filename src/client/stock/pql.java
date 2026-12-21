// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pql
implements ChangeListener {
    final /* synthetic */ ppv cbcg;

    pql(ppv ppv2) {
        this.cbcg = ppv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cbcg.bbw(this.cbcg.cbab.getValue());
    }
}

