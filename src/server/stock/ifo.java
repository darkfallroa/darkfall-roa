// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class ifo
extends WindowAdapter {
    final /* synthetic */ gmu iOf;

    ifo(gmu gmu2) {
        this.iOf = gmu2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        if (gmu.a(this.iOf) != null) {
            gmu.a(this.iOf).pV(false);
        }
        gmu.a(this.iOf, gmu.b(this.iOf).isEnabled());
        gmu.c(this.iOf);
        gmu.d(this.iOf).Uh();
        System.exit(0);
    }
}

