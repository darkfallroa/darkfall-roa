// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pda
extends FocusAdapter {
    final /* synthetic */ pcr bzpc;

    pda(pcr pcr2) {
        this.bzpc = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzpc.bzno.getText();
        float f = Float.parseFloat(string = string.replaceAll(",", "."));
        int n = (int)(f * 10.0f);
        if (n > this.bzpc.bznn.getMaximum()) {
            n = this.bzpc.bznn.getMaximum();
            this.bzpc.bzno.setText(String.valueOf(f / 10.0f));
        } else if (n < this.bzpc.bznn.getMinimum()) {
            n = this.bzpc.bznn.getMinimum();
            this.bzpc.bzno.setText(String.valueOf(f / 10.0f));
        }
        this.bzpc.bznn.setValue(n);
    }
}

