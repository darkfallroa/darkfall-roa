// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBox;

class jyy
implements ActionListener {
    final /* synthetic */ jyb ejd;

    jyy(jyb jyb2) {
        this.ejd = jyb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JCheckBox jCheckBox = (JCheckBox)actionEvent.getSource();
        Integer n2 = (Integer)this.ejd.jUs.get(jCheckBox);
        this.ejd.jVd = jCheckBox.isSelected() ? (this.ejd.jVd |= n2.intValue()) : (this.ejd.jVd &= ~n2.intValue());
        this.ejd.repaint();
    }
}

