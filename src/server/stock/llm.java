// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class llm
extends KeyAdapter {
    final /* synthetic */ iic lnk;

    llm(iic iic2) {
        this.lnk = iic2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            iic.a(this.lnk);
        }
    }
}

