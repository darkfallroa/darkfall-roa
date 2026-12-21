// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class osq
implements ActionListener {
    final /* synthetic */ osn bypz;

    osq(osn osn2) {
        this.bypz = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JCheckBox jCheckBox = (JCheckBox)actionEvent.getSource();
        this.bypz.bypq.aue(jCheckBox.isSelected());
        this.bypz.tri();
    }
}

