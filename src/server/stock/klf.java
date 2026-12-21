// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class klf
implements ActionListener {
    final /* synthetic */ JCheckBox kzx;
    final /* synthetic */ apt erX;

    klf(apt apt2, JCheckBox jCheckBox) {
        this.erX = apt2;
        this.kzx = jCheckBox;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.erX.aOg.setMultiSelectionEnabled(this.kzx.isSelected());
    }
}

