// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class gvf
extends MouseAdapter {
    final /* synthetic */ lif gRy;

    gvf(lif lif2) {
        this.gRy = lif2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1 && mouseEvent.getClickCount() == 2) {
            lif.a(this.gRy, lif.a(this.gRy), lif.a(this.gRy).lS(), lif.a(this.gRy).lR().getName());
        }
    }
}

