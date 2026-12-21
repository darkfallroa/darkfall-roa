// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofl
implements ChangeListener {
    final /* synthetic */ ofj bwzx;

    ofl(ofj ofj2) {
        this.bwzx = ofj2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bwzx.azy(this.bwzx.bwzu.cod());
    }
}

