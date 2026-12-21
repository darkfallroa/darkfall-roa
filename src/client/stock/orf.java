// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

class orf
extends FocusAdapter {
    final /* synthetic */ ora bymw;

    orf(ora ora2) {
        this.bymw = ora2;
    }

    @Override
    public void focusLost(FocusEvent focusEvent) {
        this.bymw.aaa(focusEvent);
    }
}

