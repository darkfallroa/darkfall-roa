// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;

class dih
implements ActionListener {
    final /* synthetic */ krn esl;
    final /* synthetic */ apt erX;

    dih(apt apt2, krn krn2) {
        this.erX = apt2;
        this.esl = krn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JComboBox jComboBox = (JComboBox)actionEvent.getSource();
        int n2 = jComboBox.getSelectedIndex();
        int n3 = krn.d(this.erX.aOg);
        if (n2 == 0) {
            krn.a(this.erX.aOg, 32);
        } else if (n2 == 1) {
            krn.a(this.erX.aOg, 64);
        } else if (n2 == 2) {
            krn.a(this.erX.aOg, 96);
        } else if (n2 == 3) {
            krn.a(this.erX.aOg, 128);
        } else if (n2 == 4) {
            krn.a(this.erX.aOg, 256);
        } else if (n2 == 5) {
            this.erX.aOg.setFileView(null);
            jtz jtz2 = this.erX.aOg.cfs();
            this.erX.updateUI();
        }
        krn.e(this.erX.aOg);
        if (n2 != 5) {
            if (this.erX.aOg.getFileView() == null) {
                this.erX.aOg.setFileView(krn.f(this.erX.aOg));
            }
            this.erX.updateUI();
        }
        if (krn.d(this.erX.aOg) != n3) {
            krn.f(this.erX.aOg).axD();
        }
    }
}

