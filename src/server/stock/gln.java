// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JCheckBox;
import javax.swing.JTextField;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class gln
implements ChangeListener {
    final /* synthetic */ JCheckBox hsq;
    final /* synthetic */ JTextField hsf;
    final /* synthetic */ gdq fWn;

    gln(gdq gdq2, JCheckBox jCheckBox, JTextField jTextField) {
        this.fWn = gdq2;
        this.hsq = jCheckBox;
        this.hsf = jTextField;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        if (this.hsq.isSelected()) {
            this.hsf.setEditable(true);
        } else {
            this.hsf.setEditable(false);
        }
    }
}

