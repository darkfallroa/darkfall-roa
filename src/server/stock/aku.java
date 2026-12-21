// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class aku
extends WindowAdapter {
    final /* synthetic */ fwq aEZ;

    aku(fwq fwq2) {
        this.aEZ = fwq2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        this.aEZ.aXd();
        this.aEZ.a(fwq.a(this.aEZ));
        System.exit(0);
    }
}

