// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class aqw
extends FocusAdapter {
    final /* synthetic */ adr aJb;

    aqw(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = adr.m(this.aJb).getText();
        int n2 = Integer.parseInt(string);
        if (n2 > adr.l(this.aJb).getMaximum()) {
            n2 = adr.l(this.aJb).getMaximum();
            adr.m(this.aJb).setText(String.valueOf((float)n2 / 10.0f));
        } else if (n2 < adr.l(this.aJb).getMinimum()) {
            n2 = adr.l(this.aJb).getMinimum();
            adr.m(this.aJb).setText(String.valueOf((float)n2 / 10.0f));
        }
        adr.l(this.aJb).setValue(n2);
    }
}

