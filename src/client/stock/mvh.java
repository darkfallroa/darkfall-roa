// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class mvh
extends WindowAdapter {
    final /* synthetic */ mvg bnrk;

    mvh(mvg mvg2) {
        this.bnrk = mvg2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        this.bnrk.bnrg = null;
    }
}

