// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JOptionPane;

class lvs
extends FocusAdapter {
    final /* synthetic */ hbz dSn;

    lvs(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        if (hbz.c(this.dSn) != null) {
            try {
                String string = hbz.n(this.dSn).getText();
                float f2 = Float.parseFloat(string);
                int n2 = (int)(f2 * 10.0f);
                if (n2 > hbz.m(this.dSn).getMaximum()) {
                    n2 = hbz.m(this.dSn).getMaximum();
                    hbz.n(this.dSn).setText(String.valueOf((float)n2 / 10.0f));
                } else if (n2 < hbz.m(this.dSn).getMinimum()) {
                    n2 = hbz.m(this.dSn).getMinimum();
                    hbz.n(this.dSn).setText(String.valueOf((float)n2 / 10.0f));
                }
                hbz.m(this.dSn).setValue(n2);
            }
            catch (Exception exception) {}
        } else {
            JOptionPane.showInternalMessageDialog(hbz.d(this.dSn), "Select A Missile Info Item First");
        }
    }
}

