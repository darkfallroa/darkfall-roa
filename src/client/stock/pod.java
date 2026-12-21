// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pod
implements ChangeListener {
    final /* synthetic */ poc cavm;

    pod(poc poc2) {
        this.cavm = poc2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        JSlider jSlider = (JSlider)changeEvent.getSource();
        this.cavm.bap(this.cavm.cauv.cod());
    }
}

