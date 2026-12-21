// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JTextField;

class glp
implements ActionListener {
    final /* synthetic */ JTextField hso;
    final /* synthetic */ JPanel hsp;
    final /* synthetic */ gdq fWn;

    glp(gdq gdq2, JTextField jTextField, JPanel jPanel) {
        this.fWn = gdq2;
        this.hso = jTextField;
        this.hsp = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        for (int i2 = 0; i2 < this.fWn.fH.size(); ++i2) {
            dxn dxn2 = (dxn)this.fWn.fH.get(i2);
            if (dxn2.eJE != this.hso) continue;
            if (this.fWn.fH.remove(i2) == null) break;
            break;
        }
        gdq.a(this.fWn).remove((Component)this.hsp);
        gdq.a(this.fWn).revalidate();
    }
}

