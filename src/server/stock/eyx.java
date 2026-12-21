// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class eyx
extends WindowAdapter {
    final /* synthetic */ kfl fIP;

    eyx(kfl kfl2) {
        this.fIP = kfl2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        System.exit(0);
    }
}

