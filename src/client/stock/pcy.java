// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pcy
extends FocusAdapter {
    final /* synthetic */ pcr bzpa;

    pcy(pcr pcr2) {
        this.bzpa = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzpa.bznk.getText();
        float f = Float.parseFloat(string = string.replaceAll(",", "."));
        int n = (int)(f * 10.0f);
        if (n > this.bzpa.bznj.getMaximum()) {
            n = this.bzpa.bznj.getMaximum();
            this.bzpa.bznk.setText(String.valueOf(f / 10.0f));
        } else if (n < this.bzpa.bznj.getMinimum()) {
            n = this.bzpa.bznj.getMinimum();
            this.bzpa.bznk.setText(String.valueOf(f / 10.0f));
        }
        this.bzpa.bznj.setValue(n);
    }
}

