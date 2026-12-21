// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class gvg
extends KeyAdapter {
    final /* synthetic */ lif gRy;

    gvg(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            lif.a(this.gRy, lif.a(this.gRy), lif.a(this.gRy).lS(), lif.a(this.gRy).lR().getName());
        }
    }
}

