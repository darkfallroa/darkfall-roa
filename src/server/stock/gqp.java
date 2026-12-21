// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class gqp
extends WindowAdapter {
    final /* synthetic */ frh aNM;

    gqp(frh frh2) {
        this.aNM = frh2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        frh.k(this.aNM);
    }
}

