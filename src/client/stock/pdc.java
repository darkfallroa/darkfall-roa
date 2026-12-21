// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pdc
extends FocusAdapter {
    final /* synthetic */ pcr bzpe;

    pdc(pcr pcr2) {
        this.bzpe = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzpe.bzns.getText();
        float f = Float.parseFloat(string = string.replaceAll(",", "."));
        int n = (int)(f * 10.0f);
        if (n > this.bzpe.bznr.getMaximum()) {
            n = this.bzpe.bznr.getMaximum();
            this.bzpe.bzns.setText(String.valueOf(f / 10.0f));
        } else if (n < this.bzpe.bznr.getMinimum()) {
            n = this.bzpe.bznr.getMinimum();
            this.bzpe.bzns.setText(String.valueOf(f / 10.0f));
        }
        this.bzpe.bznr.setValue(n);
    }
}

