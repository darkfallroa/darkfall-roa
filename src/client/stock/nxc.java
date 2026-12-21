// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;

class nxc
implements ActionListener {
    final /* synthetic */ nwx bwek;
    final /* synthetic */ nxb bwel;

    nxc(nxb nxb2, nwx nwx2) {
        this.bwel = nxb2;
        this.bwek = nwx2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        JComboBox jComboBox = (JComboBox)actionEvent.getSource();
        int n = jComboBox.getSelectedIndex();
        int n2 = this.bwel.bwej.Size;
        if (n == 0) {
            this.bwel.bwej.Size = 32;
        } else if (n == 1) {
            this.bwel.bwej.Size = 64;
        } else if (n == 2) {
            this.bwel.bwej.Size = 96;
        } else if (n == 3) {
            this.bwel.bwej.Size = 128;
        } else if (n == 4) {
            this.bwel.bwej.Size = 256;
        } else if (n == 5) {
            this.bwel.bwej.setFileView(null);
            lqo lqo2 = this.bwel.bwej.tfb();
            this.bwel.updateUI();
        }
        this.bwel.bwej.tex();
        if (n != 5) {
            if (this.bwel.bwej.getFileView() == null) {
                this.bwel.bwej.setFileView(this.bwel.bwej.bwdp);
            }
            this.bwel.updateUI();
        }
        if (this.bwel.bwej.Size != n2) {
            this.bwel.bwej.bwdp.tfg();
        }
    }
}

