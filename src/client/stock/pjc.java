// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JCheckBox;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pjc
implements ChangeListener {
    final /* synthetic */ JCheckBox cahy;
    final /* synthetic */ JTextField cahz;

    pjc(pix pix2, JCheckBox jCheckBox, JTextField jTextField) {
        this.cahy = jCheckBox;
        this.cahz = jTextField;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (this.cahy.isSelected()) {
            this.cahz.setEditable(true);
        } else {
            this.cahz.setEditable(false);
        }
    }
}

