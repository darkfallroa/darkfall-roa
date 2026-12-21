// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class ovy
extends FocusAdapter {
    final /* synthetic */ ovg byws;

    ovy(ovg ovg2) {
        this.byws = ovg2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        this.byws.tse();
    }
}

