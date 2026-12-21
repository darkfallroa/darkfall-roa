// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;

class pfq
extends FocusAdapter {
    final /* synthetic */ pev bzxs;

    pfq(pev pev2) {
        this.bzxs = pev2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.bzxs.bzwt != null) {
            try {
                String string = this.bzxs.bzvx.getText();
                float f = Float.parseFloat(string);
                int n = (int)(f * 10.0f);
                if (n > this.bzxs.bzvw.getMaximum()) {
                    n = this.bzxs.bzvw.getMaximum();
                    this.bzxs.bzvx.setText(String.valueOf((float)n / 10.0f));
                } else if (n < this.bzxs.bzvw.getMinimum()) {
                    n = this.bzxs.bzvw.getMinimum();
                    this.bzxs.bzvx.setText(String.valueOf((float)n / 10.0f));
                }
                this.bzxs.bzvw.setValue(n);
            }
            catch (Exception exception) {}
        } else {
            JOptionPane.showInternalMessageDialog(this.bzxs.bzma, "Select A Missile Info Item First");
        }
    }
}

