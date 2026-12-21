// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class fqo
implements ActionListener {
    final /* synthetic */ kzz eoQ;

    fqo(kzz kzz2) {
        this.eoQ = kzz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!kzz.l(this.eoQ)) {
            int n2 = JOptionPane.showInternalConfirmDialog(kzz.h(this.eoQ), "Do you want to Save Changes?");
            if (n2 == 0) {
                if (kzz.i(this.eoQ).isVisible()) {
                    kzz.c(this.eoQ, 1);
                } else {
                    kzz.c(this.eoQ, 2);
                }
                kzz.a(this.eoQ, true);
            }
            if (n2 == 1) {
                kzz.h(this.eoQ).remove(kzz.i(this.eoQ));
                kzz.h(this.eoQ).remove(kzz.g(this.eoQ));
                kzz.j(this.eoQ).setVisible(true);
                kzz.h(this.eoQ).revalidate();
                kzz.h(this.eoQ).updateUI();
            }
            return;
        }
        kzz.h(this.eoQ).remove(kzz.i(this.eoQ));
        kzz.h(this.eoQ).remove(kzz.g(this.eoQ));
        kzz.j(this.eoQ).setVisible(true);
        kzz.h(this.eoQ).revalidate();
        kzz.h(this.eoQ).updateUI();
    }
}

