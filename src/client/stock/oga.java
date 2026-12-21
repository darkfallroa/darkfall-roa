// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class oga
extends MouseAdapter {
    final /* synthetic */ ofm bxbi;

    oga(ofm ofm2) {
        this.bxbi = ofm2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bxbi.bxac)) {
                this.bxbi.bxar.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            } else if (component.equals(this.bxbi.bxai)) {
                this.bxbi.bxas.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            } else if (component.equals(this.bxbi.bxab)) {
                this.bxbi.bxat.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : DOUBLE KLIKKK!!");
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bxbi.bxai)) {
                nnf nnf2 = (nnf)this.bxbi.bxai.getSelectedValue();
                if (nnf2 != null) {
                    oec oec2 = new oec(this.bxbi.bwdk, this.bxbi.bwsw, this.bxbi.bxap);
                    oec2.aad(nnf2);
                    this.bxbi.bwdk.tdt().add(oec2);
                    oec2.setVisible(true);
                }
            } else if (component.equals(this.bxbi.bxab)) {
                // empty if block
            }
        }
    }
}

