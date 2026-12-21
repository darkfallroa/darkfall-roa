// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

class pbh
implements FocusListener {
    final /* synthetic */ ozk bzjb;
    final /* synthetic */ pbf bzjc;

    pbh(pbf pbf2, ozk ozk2) {
        this.bzjc = pbf2;
        this.bzjb = ozk2;
    }

    @Override
    public void focusGained(FocusEvent focusEvent) {
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        this.bzjc.tvw();
    }
}

