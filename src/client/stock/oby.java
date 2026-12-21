// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oby
extends MouseAdapter {
    final /* synthetic */ obj bwqt;

    oby(obj obj2) {
        this.bwqt = obj2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bwqt.bwow)) {
                this.bwqt.bwoz.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                int n = this.bwqt.bwow.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                this.bwqt.bwow.setRowSelectionInterval(n, n);
            } else {
                this.bwqt.bwpv.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                if (mouseEvent.getSource() instanceof nxw) {
                    this.bwqt.bwpx = (nxw)mouseEvent.getSource();
                } else {
                    nhv.aav(0, this.getClass().getName(), "mousePressed() : PopupSource = " + String.valueOf(mouseEvent.getSource()));
                }
            }
        } else if (mouseEvent.getModifiers() == 16) {
            Component component = (Component)mouseEvent.getSource();
            if (component instanceof nxw) {
                this.bwqt.bwqc = (String)((nxw)component).getSelectedValue();
                nhv.aav(0, this.getClass().getSimpleName(), "mousePressed() : SFJList. Selected Value = " + this.bwqt.bwqc);
            }
            if (mouseEvent.getClickCount() == 2) {
                if (component.equals(this.bwqt.bwow)) {
                    this.bwqt.thl();
                } else if (component instanceof nxw) {
                    this.bwqt.bwqc = (String)((nxw)component).getSelectedValue();
                    nhv.aav(0, this.getClass().getSimpleName(), "mousePressed() : SFJList. Selected Value = " + this.bwqt.bwqc);
                    this.bwqt.thl();
                }
            }
        }
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "actionPerformed() : somthing?");
    }
}

