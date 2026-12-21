// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class gux
extends MouseAdapter {
    final /* synthetic */ lif gRy;

    gux(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2) {
            lif.a(this.gRy, lif.b(this.gRy), lif.b(this.gRy).lS(), lif.b(this.gRy).lR().getName());
        }
    }
}

