// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class llq
extends KeyAdapter {
    final /* synthetic */ iic lnk;

    llq(iic iic2) {
        this.lnk = iic2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            int n2 = iic.b(this.lnk).getSelectedIndex();
            iic.a(this.lnk, n2);
        }
    }
}

