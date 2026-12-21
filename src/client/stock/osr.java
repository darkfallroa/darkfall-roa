// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class osr
implements ActionListener {
    final /* synthetic */ osn byqa;

    osr(osn osn2) {
        this.byqa = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JCheckBox jCheckBox = (JCheckBox)actionEvent.getSource();
        this.byqa.bypq.auf(jCheckBox.isSelected());
        this.byqa.tri();
    }
}

