// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class ijl
extends KeyAdapter {
    final /* synthetic */ con eIe;

    ijl(con con2) {
        this.eIe = con2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        con.a((con)this.eIe, (KeyEvent)keyEvent);
    }
}

