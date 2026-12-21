// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class iau
extends MouseAdapter {
    final /* synthetic */ ahw gmK;

    iau(ahw ahw2) {
        this.gmK = ahw2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(ahw.h(this.gmK))) {
                ahw.i(this.gmK).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                int n2 = ahw.h(this.gmK).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                ahw.h(this.gmK).setRowSelectionInterval(n2, n2);
            } else {
                ahw.j(this.gmK).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                if (mouseEvent.getSource() instanceof dwp) {
                    ahw.a(this.gmK, (dwp)mouseEvent.getSource());
                } else {
                    dkh.c(0, this.getClass().getName(), "mousePressed() : PopupSource = " + mouseEvent.getSource());
                }
            }
        } else if (mouseEvent.getModifiers() == 16) {
            Component component = (Component)mouseEvent.getSource();
            if (component instanceof dwp) {
                ahw.a(this.gmK, (String)((dwp)component).getSelectedValue());
                dkh.c(0, this.getClass().getSimpleName(), "mousePressed() : SFJList. Selected Value = " + ahw.k(this.gmK));
            }
            if (mouseEvent.getClickCount() == 2) {
                if (component.equals(ahw.h(this.gmK))) {
                    ahw.l(this.gmK);
                } else if (component instanceof dwp) {
                    ahw.a(this.gmK, (String)((dwp)component).getSelectedValue());
                    dkh.c(0, this.getClass().getSimpleName(), "mousePressed() : SFJList. Selected Value = " + ahw.k(this.gmK));
                    ahw.l(this.gmK);
                }
            }
        }
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "actionPerformed() : somthing?");
    }
}

