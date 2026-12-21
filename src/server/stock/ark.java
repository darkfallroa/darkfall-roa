// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class ark
extends FocusAdapter {
    final /* synthetic */ adr aJb;

    ark(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = adr.o(this.aJb).getText();
        float f2 = Float.parseFloat(string = string.replaceAll(",", "."));
        int n2 = (int)(f2 * 10.0f);
        if (n2 > adr.n(this.aJb).getMaximum()) {
            n2 = adr.n(this.aJb).getMaximum();
            adr.o(this.aJb).setText(String.valueOf(f2 / 10.0f));
        } else if (n2 < adr.n(this.aJb).getMinimum()) {
            n2 = adr.n(this.aJb).getMinimum();
            adr.o(this.aJb).setText(String.valueOf(f2 / 10.0f));
        }
        adr.n(this.aJb).setValue(n2);
    }
}

