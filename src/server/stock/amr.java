// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class amr
extends FocusAdapter {
    final /* synthetic */ adr aJb;

    amr(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        String string = adr.w(this.aJb).getText();
        float f2 = Float.parseFloat(string = string.replaceAll(",", "."));
        int n2 = (int)(f2 * 10.0f);
        if (n2 > adr.v(this.aJb).getMaximum()) {
            n2 = adr.v(this.aJb).getMaximum();
            adr.w(this.aJb).setText(String.valueOf(f2 / 10.0f));
        } else if (n2 < adr.v(this.aJb).getMinimum()) {
            n2 = adr.v(this.aJb).getMinimum();
            adr.w(this.aJb).setText(String.valueOf(f2 / 10.0f));
        }
        adr.v(this.aJb).setValue(n2);
    }
}

