// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogg
implements ChangeListener {
    final /* synthetic */ nyc bxce;
    final /* synthetic */ ogb bxcf;

    ogg(ogb ogb2, nyc nyc2) {
        this.bxcf = ogb2;
        this.bxce = nyc2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxcf.bxap.bpu(this.bxcf.bxbw.tfp());
        this.bxcf.bxbx.setEnabled(this.bxcf.bxbw.tfp());
        if (this.bxcf.bxbw.tfp()) {
            this.bxce.bqs(true);
        }
    }
}

