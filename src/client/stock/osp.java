// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class osp
implements ActionListener {
    final /* synthetic */ osn bypy;

    osp(osn osn2) {
        this.bypy = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JCheckBox jCheckBox = (JCheckBox)actionEvent.getSource();
        this.bypy.bypq.aug(jCheckBox.isSelected());
        this.bypy.tri();
    }
}

