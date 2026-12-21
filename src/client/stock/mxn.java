// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class mxn
extends WindowAdapter {
    final /* synthetic */ mxm boah;

    mxn(mxm mxm2) {
        this.boah = mxm2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        this.boah.rus();
        this.boah.aaa(this.boah.bnyk);
        System.exit(0);
    }
}

