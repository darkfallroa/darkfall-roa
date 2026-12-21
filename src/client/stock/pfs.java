// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;

class pfs
extends FocusAdapter {
    final /* synthetic */ pev bzxu;

    pfs(pev pev2) {
        this.bzxu = pev2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (this.bzxu.bzwt != null) {
            try {
                String string = this.bzxu.bzwb.getText();
                float f = Float.parseFloat(string);
                int n = (int)(f * 10.0f);
                if (n > this.bzxu.bzwa.getMaximum()) {
                    n = this.bzxu.bzwa.getMaximum();
                    this.bzxu.bzwb.setText(String.valueOf((float)n / 10.0f));
                } else if (n < this.bzxu.bzwa.getMinimum()) {
                    n = this.bzxu.bzwa.getMinimum();
                    this.bzxu.bzwb.setText(String.valueOf((float)n / 10.0f));
                }
                this.bzxu.bzwa.setValue(n);
            }
            catch (Exception exception) {}
        } else {
            JOptionPane.showInternalMessageDialog(this.bzxu.bzma, "Select A Missile Info Item First");
        }
    }
}

