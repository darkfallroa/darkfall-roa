// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class mwl
extends KeyAdapter {
    final /* synthetic */ mwk bnvi;

    mwl(mwk mwk2) {
        this.bnvi = mwk2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.bnvi.boc(this.bnvi.bnvf.getText());
        }
    }
}

