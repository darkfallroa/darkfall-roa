// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class nzu
implements ChangeListener {
    final /* synthetic */ nzt bwjj;

    nzu(nzt nzt2) {
        this.bwjj = nzt2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        float f = (float)((double)this.bwjj.bwja.getValue() / (double)this.bwjj.bwjd);
        this.bwjj.bwjc.setText(Float.toString(f));
    }
}

