// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import javax.swing.JTextField;

class pjd
implements ActionListener {
    final /* synthetic */ JTextField caia;
    final /* synthetic */ JPanel caib;
    final /* synthetic */ pix caic;

    pjd(pix pix2, JTextField jTextField, JPanel jPanel) {
        this.caic = pix2;
        this.caia = jTextField;
        this.caib = jPanel;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        for (int i = 0; i < this.caic.abzz.size(); ++i) {
            plo plo2 = (plo)this.caic.abzz.get(i);
            if (plo2.caog != this.caia) continue;
            if (this.caic.abzz.remove(i) == null) break;
            break;
        }
        this.caic.cahe.remove((Component)this.caib);
        this.caic.cahe.revalidate();
    }
}

