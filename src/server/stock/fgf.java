// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class fgf
extends WindowAdapter {
    final /* synthetic */ jkh gbJ;

    fgf(jkh jkh2) {
        this.gbJ = jkh2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        jkh.a(this.gbJ, windowEvent);
    }
}

