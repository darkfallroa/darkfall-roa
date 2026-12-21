// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class nyd
implements ChangeListener {
    final /* synthetic */ nyc bwft;

    nyd(nyc nyc2) {
        this.bwft = nyc2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        this.bwft.bwbu = true;
    }
}

