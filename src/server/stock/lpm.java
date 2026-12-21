// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class lpm
extends MouseAdapter {
    final /* synthetic */ jyc dZd;

    lpm(jyc jyc2) {
        this.dZd = jyc2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(jyc.h(this.dZd).getList())) {
                jyc.i(this.dZd).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            }
            if (component.equals(jyc.j(this.dZd).getList())) {
                jyc.k(this.dZd).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            eyb eyb2;
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : DOUBLE KLIKKK!!");
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(jyc.j(this.dZd).getList()) && (eyb2 = (eyb)jyc.j(this.dZd).getList().getSelectedValue()) != null) {
                ebg ebg2 = new ebg(jyc.l(this.dZd), jyc.m(this.dZd), jyc.b(this.dZd));
                ebg2.c(eyb2);
                jyc.l(this.dZd).aVC().add(ebg2);
                ebg2.setVisible(true);
            }
        }
    }
}

