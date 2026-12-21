// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import spenefett.util.SFVector3;

class oaz
extends MouseMotionAdapter {
    final /* synthetic */ oac bwnp;
    final /* synthetic */ oaw bwnq;

    oaz(oaw oaw2, oac oac2) {
        this.bwnq = oaw2;
        this.bwnp = oac2;
    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        if (this.bwnq.bwnh) {
            SFVector3 sFVector3 = this.bwnq.aab(this.bwnq.bwni);
            SFVector3 sFVector32 = this.bwnq.aab(mouseEvent.getPoint());
            sFVector32.subtract(sFVector3);
            oac.Position.subtract(sFVector32);
        }
        this.bwnq.bwni.x = mouseEvent.getX();
        this.bwnq.bwni.y = mouseEvent.getY();
        this.bwnq.tha();
        this.bwnq.repaint();
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        this.bwnq.bwni.x = mouseEvent.getX();
        this.bwnq.bwni.y = mouseEvent.getY();
        this.bwnq.repaint();
    }
}

