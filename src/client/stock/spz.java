// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class spz
extends MouseAdapter {
    final /* synthetic */ spr cyvx;
    final /* synthetic */ spy cyvy;

    spz(spy spy2, spr spr2) {
        this.cyvy = spy2;
        this.cyvx = spr2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        this.cyvy.cyvu = -1;
        this.cyvy.cyvv = -1;
        this.cyvy.aax(mouseEvent);
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        this.cyvy.cyvu = -1;
        this.cyvy.cyvv = -1;
        this.cyvy.cyvw.yuf();
    }
}

