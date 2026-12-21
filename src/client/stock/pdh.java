// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pdh
extends FocusAdapter {
    final /* synthetic */ pcr bzpj;

    pdh(pcr pcr2) {
        this.bzpj = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzpj.bznw.getText();
        float f = Float.parseFloat(string = string.replaceAll(",", "."));
        int n = (int)(f * 10.0f);
        if (n > this.bzpj.bznv.getMaximum()) {
            n = this.bzpj.bznv.getMaximum();
            this.bzpj.bznw.setText(String.valueOf(f / 10.0f));
        } else if (n < this.bzpj.bznv.getMinimum()) {
            n = this.bzpj.bznv.getMinimum();
            this.bzpj.bznw.setText(String.valueOf(f / 10.0f));
        }
        this.bzpj.bznv.setValue(n);
    }
}

