// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JList;

class gos
implements ActionListener {
    final /* synthetic */ JList hwZ;
    final /* synthetic */ con eIe;

    gos(con con2, JList jList) {
        this.eIe = con2;
        this.hwZ = jList;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand() == "Select All") {
            int n2 = this.hwZ.getModel().getSize();
            for (int i2 = 0; i2 < n2; ++i2) {
                ((esx)this.hwZ.getModel().getElementAt(i2)).setSelected(true);
            }
            this.hwZ.repaint();
        } else if (actionEvent.getActionCommand() == "Select None") {
            int n3 = this.hwZ.getModel().getSize();
            for (int i3 = 0; i3 < n3; ++i3) {
                ((esx)this.hwZ.getModel().getElementAt(i3)).setSelected(false);
            }
            this.hwZ.repaint();
        }
    }
}

