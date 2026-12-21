// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;

class pfh
extends FocusAdapter {
    final /* synthetic */ pev bzxi;

    pfh(pev pev2) {
        this.bzxi = pev2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.bzxi.bzwt != null) {
            try {
                String string = this.bzxi.bzvk.getText();
                float f = Float.parseFloat(string);
                int n = (int)(f * 10.0f);
                if (n > this.bzxi.bzvj.getMaximum()) {
                    n = this.bzxi.bzvj.getMaximum();
                    this.bzxi.bzvk.setText(String.valueOf((float)n / 10.0f));
                } else if (n < this.bzxi.bzvj.getMinimum()) {
                    n = this.bzxi.bzvj.getMinimum();
                    this.bzxi.bzvk.setText(String.valueOf((float)n / 10.0f));
                }
                this.bzxi.bzvj.setValue(n);
            }
            catch (Exception exception) {}
        } else {
            JOptionPane.showInternalMessageDialog(this.bzxi.bzma, "Select A Missile Info Item First");
        }
    }
}

