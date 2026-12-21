// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

class pgc
implements ActionListener {
    final /* synthetic */ pfv caae;

    pgc(pfv pfv2) {
        this.caae = pfv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (!this.caae.bzzx) {
            int n = JOptionPane.showInternalConfirmDialog(this.caae.bzma, "Do you want to Save Changes?");
            if (n == 0) {
                if (this.caae.bzyu.isVisible()) {
                    this.caae.edm(1);
                } else {
                    this.caae.edm(2);
                }
                this.caae.bzzx = true;
            }
            if (n == 1) {
                this.caae.bzma.remove(this.caae.bzyu);
                this.caae.bzma.remove(this.caae.bzyf);
                this.caae.bzyb.setVisible(true);
                this.caae.bzma.revalidate();
                this.caae.bzma.updateUI();
            }
            return;
        }
        this.caae.bzma.remove(this.caae.bzyu);
        this.caae.bzma.remove(this.caae.bzyf);
        this.caae.bzyb.setVisible(true);
        this.caae.bzma.revalidate();
        this.caae.bzma.updateUI();
    }
}

