// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class phx
implements ChangeListener {
    phx(phu phu2) {
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        phu.cafc.setText(String.valueOf(phu.cafb.getValue()));
    }
}

