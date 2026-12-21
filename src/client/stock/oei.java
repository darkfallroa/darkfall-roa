// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class oei
implements ChangeListener {
    final /* synthetic */ oec bwxh;

    oei(oec oec2) {
        this.bwxh = oec2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bwxh.azy(this.bwxh.bwwz.cod());
    }
}

