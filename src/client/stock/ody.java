// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class ody
extends MouseAdapter {
    static final /* synthetic */ boolean bwvz;
    final /* synthetic */ ocs bwwa;

    ody(ocs ocs2) {
        this.bwwa = ocs2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bwwa.bwst)) {
                this.bwwa.bwsy.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                int n = this.bwwa.bwst.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                this.bwwa.bwst.setRowSelectionInterval(n, n);
            } else if (component.equals(this.bwwa.bwtp)) {
                int n = this.bwwa.bwtp.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                this.bwwa.bwtp.setRowSelectionInterval(n, n);
                nnh nnh2 = this.bwwa.bwtp.tle();
                if (nnh2 != null && nnh2 instanceof nnh) {
                    this.bwwa.tiw();
                } else {
                    nhv.aav(4, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : Nothing is selected, or wrong type of object!");
                }
            } else if (!(component.equals(this.bwwa.bwsr) || component.equals(this.bwwa.bwta.tfn()) || component.equals(this.bwwa.bwtb.tfn()))) {
                if (component.equals(this.bwwa.bwss) || component.equals(this.bwwa.bwss.getTableHeader())) {
                    this.bwwa.bwsz.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                    int n = this.bwwa.bwss.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    if (n != -1) {
                        this.bwwa.bwss.setRowSelectionInterval(n, n);
                    }
                } else if (component.equals(this.bwwa.bwsu)) {
                    this.bwwa.bwsx.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                    int n = this.bwwa.bwsu.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    this.bwwa.bwsu.setRowSelectionInterval(n, n);
                }
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(this.bwwa.bwsr)) {
                int n = this.bwwa.bwsr.getSelectedRow();
                nnb nnb2 = ((ofh)this.bwwa.bwsr.getModel()).ecf(n);
                String string = null;
                if (nnb2 != null) {
                    string = nnb2.ral();
                    this.bwwa.bvu(string);
                }
            } else if (!component.equals(this.bwwa.bwtb.tfn())) {
                if (component.equals(this.bwwa.bwst)) {
                    nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : LALALALLAA");
                    int n = this.bwwa.bwst.getSelectedRow();
                    nnn nnn2 = ((ohe)this.bwwa.bwst.getModel()).ecm(n);
                    if (!bwvz && nnn2 == null) {
                        throw new AssertionError();
                    }
                    ogx ogx2 = new ogx(this.bwwa.bwdk, "Transition [" + nnn2.getName() + "]", this.bwwa.bwsw, nnn2);
                    this.bwwa.bwdk.tdt().add(ogx2);
                    ogx2.setVisible(true);
                } else if (component.equals(this.bwwa.bwtp)) {
                    nnh nnh3 = null;
                    nnh nnh4 = this.bwwa.bwtp.tle();
                    if (nnh4 != null && nnh4 instanceof nnh) {
                        nnh3 = nnh4;
                        ofm ofm2 = new ofm(this.bwwa.bwdk, nnh3, this.bwwa.bwsw);
                        this.bwwa.bwdk.tdt().add(ofm2);
                        ofm2.setVisible(true);
                    } else {
                        nhv.aav(4, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : Nothing is selected, or wrong type of object!");
                    }
                } else if (component.equals(this.bwwa.bwss)) {
                    int n = this.bwwa.bwss.getSelectedRow();
                    if (n != -1) {
                        nmu nmu2 = ((oeb)this.bwwa.bwss.getModel()).ecg(n);
                        oea oea2 = new oea(nmu2);
                        this.bwwa.bwdk.tdt().add(oea2);
                        oea2.setVisible(true);
                    }
                } else if (component.equals(this.bwwa.bwta.tfn())) {
                    afk afk2 = (afk)this.bwwa.bwta.tfn().getSelectedValue();
                    if (afk2 != null) {
                        ohg ohg2 = new ohg(this.bwwa.bwsw, afk2);
                        ohg2.aac(this.bwwa.bwdk);
                        this.bwwa.bwdk.tdt().add(ohg2);
                        ohg2.setVisible(true);
                    }
                } else if (component.equals(this.bwwa.bwsu)) {
                    int n = this.bwwa.bwsu.getRowCount();
                    nnl[] nnlArray = new nnl[n];
                    for (int i = 0; i < n; ++i) {
                        nnlArray[i] = ((ogq)this.bwwa.bwsu.getModel()).ecl(i);
                    }
                    ocn ocn2 = new ocn(this.bwwa.bwdk, "Tracks", this.bwwa.bwsw.getGUID(), nnlArray);
                    this.bwwa.bwdk.tdt().add(ocn2);
                    ocn2.setVisible(true);
                }
            }
        }
    }

    static {
        bwvz = !ocs.class.desiredAssertionStatus();
    }
}

