// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class een
extends KeyAdapter {
    final /* synthetic */ gzz fgF;

    private een(gzz gzz2) {
        this.fgF = gzz2;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {
        this.fgF.awK = true;
    }

    /* synthetic */ een(gzz gzz2, kxe kxe2) {
        this(gzz2);
    }
}

