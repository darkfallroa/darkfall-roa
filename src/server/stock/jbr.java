// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class jbr
extends KeyAdapter {
    final /* synthetic */ dee juA;

    jbr(dee dee2) {
        this.juA = dee2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            try {
                dee.a(this.juA, dee.a(this.juA), dee.a(this.juA).lS(), dee.a(this.juA).lR().getName());
            }
            catch (Exception exception) {
                dkh.c(0, this.getClass().getName(), "Directory");
            }
        }
    }
}

