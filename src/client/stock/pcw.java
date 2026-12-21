// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class pcw
extends FocusAdapter {
    final /* synthetic */ pcr bzoy;

    pcw(pcr pcr2) {
        this.bzoy = pcr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = this.bzoy.bzng.getText();
        int n = Integer.parseInt(string);
        if (n > this.bzoy.bznf.getMaximum()) {
            n = this.bzoy.bznf.getMaximum();
            this.bzoy.bzng.setText(String.valueOf((float)n / 10.0f));
        } else if (n < this.bzoy.bznf.getMinimum()) {
            n = this.bzoy.bznf.getMinimum();
            this.bzoy.bzng.setText(String.valueOf((float)n / 10.0f));
        }
        this.bzoy.bznf.setValue(n);
    }
}

