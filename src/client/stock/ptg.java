// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ptg
implements ActionListener {
    final /* synthetic */ psb cbmi;

    ptg(psb psb2) {
        this.cbmi = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (this.cbmi.cbib.isSelected()) {
            this.cbmi.cbio.setEditable(true);
            this.cbmi.cbio.setEnabled(true);
        } else {
            this.cbmi.cbio.setText("");
            this.cbmi.cbio.setEditable(false);
            this.cbmi.cbio.setEnabled(false);
        }
    }
}

