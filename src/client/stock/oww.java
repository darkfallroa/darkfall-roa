// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class oww
extends WindowAdapter {
    final /* synthetic */ owv byxq;

    oww(owv owv2) {
        this.byxq = owv2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        this.byxq.aaa(windowEvent);
    }
}

