// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ojy
implements ChangeListener {
    final /* synthetic */ ojv bxjv;

    ojy(ojv ojv2) {
        this.bxjv = ojv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxjv.bxjq.ecp(this.bxjv.bxjo.getValue());
        this.bxjv.bxjp.setText(Integer.toString(this.bxjv.bxjo.getValue()));
    }
}

