// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jxi
implements ActionListener {
    final /* synthetic */ clw cFm;

    jxi(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (clw.h(this.cFm).isSelected()) {
            clw.i(this.cFm).setEditable(true);
            clw.i(this.cFm).setEnabled(true);
        } else {
            clw.i(this.cFm).setText("");
            clw.i(this.cFm).setEditable(false);
            clw.i(this.cFm).setEnabled(false);
        }
    }
}

