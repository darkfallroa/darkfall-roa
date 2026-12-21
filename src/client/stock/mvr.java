// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class mvr
extends WindowAdapter {
    final /* synthetic */ mvq bntd;

    mvr(mvq mvq2) {
        this.bntd = mvq2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        if (this.bntd.bnsa != null) {
            this.bntd.bnsa.boh(false);
        }
        this.bntd.boj(this.bntd.bnsq.isEnabled());
        this.bntd.rsg();
        this.bntd.bnrz.rru();
        System.exit(0);
    }
}

