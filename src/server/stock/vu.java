// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import spenefett.util.SFVector3;

class vu
extends MouseMotionAdapter {
    final /* synthetic */ jyb Ug;
    final /* synthetic */ ikq Uh;

    vu(ikq ikq2, jyb jyb2) {
        this.Uh = ikq2;
        this.Ug = jyb2;
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        if (this.Uh.iVd) {
            SFVector3 sFVector3 = this.Uh.g(this.Uh.iVe);
            SFVector3 sFVector32 = this.Uh.g(mouseEvent.getPoint());
            sFVector32.subtract(sFVector3);
            jyb.Position.subtract(sFVector32);
        }
        this.Uh.iVe.x = mouseEvent.getX();
        this.Uh.iVe.y = mouseEvent.getY();
        this.Uh.bFP();
        this.Uh.repaint();
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        this.Uh.iVe.x = mouseEvent.getX();
        this.Uh.iVe.y = mouseEvent.getY();
        this.Uh.repaint();
    }
}

