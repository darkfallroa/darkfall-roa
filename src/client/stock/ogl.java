// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class ogl
extends MouseAdapter {
    final /* synthetic */ ogb bxck;

    ogl(ogb ogb2) {
        this.bxck = ogb2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bxck.bxbs.tfn())) {
                this.bxck.bxar.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            }
            if (component.equals(this.bxck.bxbt.tfn())) {
                this.bxck.bxas.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            nnf nnf2;
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : DOUBLE KLIKKK!!");
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bxck.bxbt.tfn()) && (nnf2 = (nnf)this.bxck.bxbt.tfn().getSelectedValue()) != null) {
                oec oec2 = new oec(this.bxck.bwdk, this.bxck.bwsw, this.bxck.bxap);
                oec2.aad(nnf2);
                this.bxck.bwdk.tdt().add(oec2);
                oec2.setVisible(true);
            }
        }
    }
}

