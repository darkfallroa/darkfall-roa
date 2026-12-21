// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class oaq
implements ActionListener {
    final /* synthetic */ oac bwmy;

    oaq(oac oac2) {
        this.bwmy = oac2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JCheckBox jCheckBox = (JCheckBox)actionEvent.getSource();
        Integer n = (Integer)this.bwmy.bwkp.get(jCheckBox);
        this.bwmy.bwmh = jCheckBox.isSelected() ? (this.bwmy.bwmh |= n.intValue()) : (this.bwmy.bwmh &= ~n.intValue());
        this.bwmy.repaint();
    }
}

