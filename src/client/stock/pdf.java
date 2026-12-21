// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pdf
extends FocusAdapter {
    final /* synthetic */ pcr bzph;

    pdf(pcr pcr2) {
        this.bzph = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzph.bzoa.getText();
        float f = Float.parseFloat(string = string.replaceAll(",", "."));
        int n = (int)(f * 10.0f);
        if (n > this.bzph.bznz.getMaximum()) {
            n = this.bzph.bznz.getMaximum();
            this.bzph.bzoa.setText(String.valueOf(f / 10.0f));
        } else if (n < this.bzph.bznz.getMinimum()) {
            n = this.bzph.bznz.getMinimum();
            this.bzph.bzoa.setText(String.valueOf(f / 10.0f));
        }
        this.bzph.bznz.setValue(n);
    }
}

