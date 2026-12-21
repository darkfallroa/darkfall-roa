// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class jfk
extends MouseAdapter {
    final /* synthetic */ ghw eoI;

    jfk(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(ghw.i(this.eoI))) {
                ghw.j(this.eoI).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            } else if (component.equals(ghw.k(this.eoI))) {
                ghw.l(this.eoI).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            } else if (component.equals(ghw.m(this.eoI))) {
                ghw.n(this.eoI).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : DOUBLE KLIKKK!!");
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(ghw.k(this.eoI))) {
                eyb eyb2 = (eyb)ghw.k(this.eoI).getSelectedValue();
                if (eyb2 != null) {
                    ebg ebg2 = new ebg(ghw.o(this.eoI), ghw.p(this.eoI), ghw.b(this.eoI));
                    ebg2.c(eyb2);
                    ghw.o(this.eoI).aVC().add(ebg2);
                    ebg2.setVisible(true);
                }
            } else if (component.equals(ghw.m(this.eoI))) {
                // empty if block
            }
        }
    }
}

