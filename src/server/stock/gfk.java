// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class gfk
extends MouseAdapter {
    final /* synthetic */ lij hhV;

    gfk(lij lij2) {
        this.hhV = lij2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        lij.a(this.hhV, mouseEvent);
    }
}

