// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ofk
implements ChangeListener {
    final /* synthetic */ ofj bwzw;

    ofk(ofj ofj2) {
        this.bwzw = ofj2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bwzw.azz(this.bwzw.bwzt.cod());
    }
}

