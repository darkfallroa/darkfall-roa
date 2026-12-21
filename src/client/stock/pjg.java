// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JTextField;

class pjg
implements ActionListener {
    final /* synthetic */ JTextField caih;
    final /* synthetic */ JPanel caii;
    final /* synthetic */ pix caij;

    pjg(pix pix2, JTextField jTextField, JPanel jPanel) {
        this.caij = pix2;
        this.caih = jTextField;
        this.caii = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        for (int i = 0; i < this.caij.abzz.size(); ++i) {
            plo plo2 = (plo)this.caij.abzz.get(i);
            if (plo2.caog != this.caih) continue;
            this.caij.abzz.remove(i);
            break;
        }
        this.caij.cahe.remove((Component)this.caii);
        this.caij.cahe.revalidate();
    }
}

