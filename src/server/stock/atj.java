// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class atj
extends WindowAdapter {
    final /* synthetic */ jdu bcn;

    atj(jdu jdu2) {
        this.bcn = jdu2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        System.exit(0);
    }
}

