// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ojz
implements ChangeListener {
    final /* synthetic */ ojv bxjw;

    ojz(ojv ojv2) {
        this.bxjw = ojv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxjw.bxjq.baf(this.bxjw.bxji.getValue());
        this.bxjw.bxjj.setText(Integer.toString(this.bxjw.bxji.getValue()));
    }
}

