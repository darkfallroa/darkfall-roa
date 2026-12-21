// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class deq
extends WindowAdapter {
    final /* synthetic */ lbx epG;

    deq(lbx lbx2) {
        this.epG = lbx2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        lbx.a(this.epG, null);
    }
}

