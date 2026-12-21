// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jxe
implements ActionListener {
    final /* synthetic */ clw cFm;

    jxe(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (clw.t(this.cFm).isSelected()) {
            clw.u(this.cFm).setValue(0);
            clw.v(this.cFm).setValue(0);
            clw.w(this.cFm).setValue(0);
            clw.u(this.cFm).setEnabled(false);
            clw.v(this.cFm).setEnabled(false);
            clw.w(this.cFm).setEnabled(false);
        } else {
            clw.u(this.cFm).setEnabled(true);
            clw.v(this.cFm).setEnabled(true);
            clw.w(this.cFm).setEnabled(true);
        }
    }
}

