// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class fym
extends WindowAdapter {
    final /* synthetic */ ing dTn;

    fym(ing ing2) {
        this.dTn = ing2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        ing.a(this.dTn, windowEvent);
    }
}

