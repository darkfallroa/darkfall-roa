// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class pbn
implements FocusListener {
    final /* synthetic */ ozk bzjo;
    final /* synthetic */ pbl bzjp;

    pbn(pbl pbl2, ozk ozk2) {
        this.bzjp = pbl2;
        this.bzjo = ozk2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        this.bzjp.twa();
    }
}

