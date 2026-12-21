// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import spenefett.util.SFVector3;

class vr
extends MouseAdapter {
    final /* synthetic */ jyb Ug;
    final /* synthetic */ ikq Uh;

    vr(ikq ikq2, jyb jyb2) {
        this.Uh = ikq2;
        this.Ug = jyb2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if ((mouseEvent.getModifiers() & 0x10) != 0) {
            this.Uh.fqy = true;
            if (mouseEvent.getClickCount() == 2) {
                if (this.Uh.ejd.jUp != null) {
                    if (this.Uh.ejd.jUK == null) {
                        Point point = ikq.a(this.Uh, this.Uh.g(this.Uh.iVe));
                        if (this.Uh.h(point)) {
                            this.Uh.ejd.jUq.clear();
                            this.Uh.ejd.jUq.add(point);
                            this.Uh.ejd.bVQ();
                        }
                        SFVector3 sFVector3 = ((czz)jyb.a((jyb)this.Uh.ejd, (int)this.Uh.ejd.jUp.x).get((int)this.Uh.ejd.jUp.y)).eiZ.createCopy();
                        gky gky2 = (gky)this.Uh.ejd.fx.g(4097);
                        gky2.hD(bvd.cVT);
                        gky2.l(bvd.cUO);
                        gky2.wu(116);
                        gky2.setPosition(sFVector3);
                        this.Uh.ejd.fx.a(gky2);
                    } else {
                        czz czz2 = (czz)jyb.a(this.Uh.ejd, this.Uh.ejd.jUp.x).get(this.Uh.ejd.jUp.y);
                        this.Uh.ejd.jUK.a(this.Uh.ejd.jUp.x, czz2.eiZ, czz2.eiY);
                    }
                } else if (this.Uh.ejd.jUK != null) {
                    SFVector3 sFVector3 = this.Uh.g(this.Uh.iVe);
                    this.Uh.ejd.jUK.a(16384, sFVector3, "");
                }
            } else {
                this.Uh.bFP();
            }
            this.Uh.repaint();
        }
        if ((mouseEvent.getModifiers() & 8) != 0) {
            this.Uh.iVd = true;
        }
        if ((mouseEvent.getModifiers() & 4) != 0) {
            this.Uh.iVc = true;
            this.Uh.bFP();
            this.Uh.repaint();
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        if ((mouseEvent.getModifiers() & 0x10) != 0) {
            this.Uh.fqy = false;
        }
        if ((mouseEvent.getModifiers() & 8) != 0) {
            this.Uh.iVd = false;
        }
        if ((mouseEvent.getModifiers() & 4) != 0) {
            this.Uh.iVc = false;
        }
    }
}

