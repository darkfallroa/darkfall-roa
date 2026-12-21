// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;

class pez
extends FocusAdapter {
    final /* synthetic */ pev bzxa;

    pez(pev pev2) {
        this.bzxa = pev2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.bzxa.bzwt != null) {
            try {
                String string = this.bzxa.bzwj.getText();
                float f = Float.parseFloat(string);
                int n = (int)(f * 10.0f);
                if (n > this.bzxa.bzwi.getMaximum()) {
                    n = this.bzxa.bzwi.getMaximum();
                    this.bzxa.bzwj.setText(String.valueOf((float)n / 10.0f));
                } else if (n < this.bzxa.bzwi.getMinimum()) {
                    n = this.bzxa.bzwi.getMinimum();
                    this.bzxa.bzwj.setText(String.valueOf((float)n / 10.0f));
                }
                this.bzxa.bzwi.setValue(n);
            }
            catch (Exception exception) {}
        } else {
            JOptionPane.showInternalMessageDialog(this.bzxa.bzma, "Select A Missile Info Item First");
        }
    }
}

