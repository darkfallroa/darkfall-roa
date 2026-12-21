// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class phw
implements ChangeListener {
    phw(phu phu2) {
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        phu.caey.setText(String.valueOf(phu.caez.getValue()));
    }
}

