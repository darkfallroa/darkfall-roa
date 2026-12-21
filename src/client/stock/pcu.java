// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pcu
extends FocusAdapter {
    final /* synthetic */ pcr bzow;

    pcu(pcr pcr2) {
        this.bzow = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzow.bznc.getText();
        float f = Float.parseFloat(string = string.replaceAll(",", "."));
        int n = (int)(f * 10.0f);
        if (n > this.bzow.bznb.getMaximum()) {
            n = this.bzow.bznb.getMaximum();
            this.bzow.bznc.setText(String.valueOf(f / 10.0f));
        } else if (n < this.bzow.bznb.getMinimum()) {
            n = this.bzow.bznb.getMinimum();
            this.bzow.bznc.setText(String.valueOf(f / 10.0f));
        }
        this.bzow.bznb.setValue(n);
    }
}

