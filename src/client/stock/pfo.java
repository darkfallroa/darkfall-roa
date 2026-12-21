// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;

class pfo
extends FocusAdapter {
    final /* synthetic */ pev bzxq;

    pfo(pev pev2) {
        this.bzxq = pev2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.bzxq.bzwt != null) {
            try {
                String string = this.bzxq.bzvt.getText();
                float f = Float.parseFloat(string);
                int n = (int)(f * 10.0f);
                if (n > this.bzxq.bzvs.getMaximum()) {
                    n = this.bzxq.bzvs.getMaximum();
                    this.bzxq.bzvt.setText(String.valueOf((float)n / 10.0f));
                } else if (n < this.bzxq.bzvs.getMinimum()) {
                    n = this.bzxq.bzvs.getMinimum();
                    this.bzxq.bzvt.setText(String.valueOf((float)n / 10.0f));
                }
                this.bzxq.bzvs.setValue(n);
            }
            catch (Exception exception) {}
        } else {
            JOptionPane.showInternalMessageDialog(this.bzxq.bzma, "Select A Missile Info Item First");
        }
    }
}

