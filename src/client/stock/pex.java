// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;

class pex
extends FocusAdapter {
    final /* synthetic */ pev bzwy;

    pex(pev pev2) {
        this.bzwy = pev2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.bzwy.bzwt != null) {
            try {
                String string = this.bzwy.bzwf.getText();
                float f = Float.parseFloat(string);
                int n = (int)(f * 10.0f);
                if (n > this.bzwy.bzwe.getMaximum()) {
                    n = this.bzwy.bzwe.getMaximum();
                    this.bzwy.bzwf.setText(String.valueOf((float)n / 10.0f));
                } else if (n < this.bzwy.bzwe.getMinimum()) {
                    n = this.bzwy.bzwe.getMinimum();
                    this.bzwy.bzwf.setText(String.valueOf((float)n / 10.0f));
                }
                this.bzwy.bzwe.setValue(n);
            }
            catch (Exception exception) {}
        } else {
            JOptionPane.showInternalMessageDialog(this.bzwy.bzma, "Select A Missile Info Item First");
        }
    }
}

