// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class pui
extends MouseAdapter {
    final /* synthetic */ pug cbnx;

    pui(pug pug2) {
        this.cbnx = pug2;
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        this.cbnx.aav(mouseEvent);
    }
}

