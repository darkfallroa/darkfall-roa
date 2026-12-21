// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class bfn
extends MouseAdapter {
    final /* synthetic */ adr aJb;

    bfn(adr adr2) {
        this.aJb = adr2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            adr.a(this.aJb);
            adr.b(this.aJb);
        }
    }
}

