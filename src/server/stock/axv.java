// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class axv
implements ActionListener {
    final /* synthetic */ iav bok;

    axv(iav iav2) {
        this.bok = iav2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JCheckBox jCheckBox = (JCheckBox)actionEvent.getSource();
        iav.c(this.bok).os(jCheckBox.isSelected());
        iav.b(this.bok);
    }
}

