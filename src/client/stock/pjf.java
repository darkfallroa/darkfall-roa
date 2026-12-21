// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JCheckBox;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pjf
implements ChangeListener {
    final /* synthetic */ JCheckBox caif;
    final /* synthetic */ JTextField caig;

    pjf(pix pix2, JCheckBox jCheckBox, JTextField jTextField) {
        this.caif = jCheckBox;
        this.caig = jTextField;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (this.caif.isSelected()) {
            this.caig.setEditable(true);
        } else {
            this.caig.setEditable(false);
        }
    }
}

