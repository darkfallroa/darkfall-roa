// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class gmz
extends WindowAdapter {
    final /* synthetic */ lsm huk;

    gmz(lsm lsm2) {
        this.huk = lsm2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        System.exit(0);
    }
}

