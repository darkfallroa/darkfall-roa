// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class guz
extends KeyAdapter {
    final /* synthetic */ lif gRy;

    guz(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            lif.a(this.gRy, lif.b(this.gRy), lif.b(this.gRy).lS(), lif.b(this.gRy).lR().getName());
        }
    }
}

