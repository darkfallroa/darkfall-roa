// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import spenefett.util.SFVector3;

class oax
extends MouseAdapter {
    final /* synthetic */ oac bwnl;
    final /* synthetic */ oaw bwnm;

    oax(oaw oaw2, oac oac2) {
        this.bwnm = oaw2;
        this.bwnl = oac2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if ((mouseEvent.getModifiers() & 0x10) != 0) {
            this.bwnm.bmph = true;
            if (mouseEvent.getClickCount() == 2) {
                if (this.bwnm.bwnk.bwkm != null) {
                    if (this.bwnm.bwnk.bwlh == null) {
                        Point point = this.bwnm.akz(this.bwnm.aab(this.bwnm.bwni));
                        if (this.bwnm.aac(point)) {
                            this.bwnm.bwnk.bwkn.clear();
                            this.bwnm.bwnk.bwkn.add(point);
                            this.bwnm.bwnk.tgv();
                        }
                        SFVector3 sFVector3 = ((oba)this.bwnm.bwnk.ebx((int)this.bwnm.bwnk.bwkm.x).get((int)this.bwnm.bwnk.bwkm.y)).bwns.createCopy();
                        hge hge2 = (hge)this.bwnm.bwnk.bwdk.aac(4097);
                        hge2.bfa(net.boyu);
                        hge2.aal(net.bowf);
                        hge2.cvj(116);
                        hge2.setPosition(sFVector3);
                        this.bwnm.bwnk.bwdk.aaa(hge2);
                    } else {
                        oba oba2 = (oba)this.bwnm.bwnk.ebx(this.bwnm.bwnk.bwkm.x).get(this.bwnm.bwnk.bwkm.y);
                        this.bwnm.bwnk.bwlh.aab(this.bwnm.bwnk.bwkm.x, oba2.bwns, oba2.bwnr);
                    }
                } else if (this.bwnm.bwnk.bwlh != null) {
                    SFVector3 sFVector3 = this.bwnm.aab(this.bwnm.bwni);
                    this.bwnm.bwnk.bwlh.aab(16384, sFVector3, "");
                }
            } else {
                this.bwnm.tha();
            }
            this.bwnm.repaint();
        }
        if ((mouseEvent.getModifiers() & 8) != 0) {
            this.bwnm.bwnh = true;
        }
        if ((mouseEvent.getModifiers() & 4) != 0) {
            this.bwnm.bwng = true;
            this.bwnm.tha();
            this.bwnm.repaint();
        }
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        if ((mouseEvent.getModifiers() & 0x10) != 0) {
            this.bwnm.bmph = false;
        }
        if ((mouseEvent.getModifiers() & 8) != 0) {
            this.bwnm.bwnh = false;
        }
        if ((mouseEvent.getModifiers() & 4) != 0) {
            this.bwnm.bwng = false;
        }
    }
}

