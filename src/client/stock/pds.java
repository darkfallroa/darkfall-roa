// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pds
extends FocusAdapter {
    final /* synthetic */ pcr bzpw;

    pds(pcr pcr2) {
        this.bzpw = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzpw.bzmq.getText();
        float f = Float.parseFloat(string = string.replaceAll(",", "."));
        int n = (int)(f * 10.0f);
        if (n > this.bzpw.bzmp.getMaximum()) {
            n = this.bzpw.bzmp.getMaximum();
            this.bzpw.bzmq.setText(String.valueOf(f / 10.0f));
        } else if (n < this.bzpw.bzmp.getMinimum()) {
            n = this.bzpw.bzmp.getMinimum();
            this.bzpw.bzmq.setText(String.valueOf(f / 10.0f));
        }
        this.bzpw.bzmp.setValue(n);
    }
}

