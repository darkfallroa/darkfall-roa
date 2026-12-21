// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class nxd
implements ActionListener {
    final /* synthetic */ JCheckBox bwem;
    final /* synthetic */ nxb bwen;

    nxd(nxb nxb2, JCheckBox jCheckBox) {
        this.bwen = nxb2;
        this.bwem = jCheckBox;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwen.bwej.setMultiSelectionEnabled(this.bwem.isSelected());
    }
}

