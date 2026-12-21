// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class ksg
extends MouseAdapter {
    static final /* synthetic */ boolean s;
    final /* synthetic */ bkz abr;

    ksg(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        if (mouseEvent.getModifiers() == 4) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(bkz.n(this.abr))) {
                bkz.o(this.abr).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                int n2 = bkz.n(this.abr).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                bkz.n(this.abr).setRowSelectionInterval(n2, n2);
            } else if (component.equals(bkz.p(this.abr))) {
                int n3 = bkz.p(this.abr).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                bkz.p(this.abr).setRowSelectionInterval(n3, n3);
                hb hb2 = bkz.p(this.abr).bTb();
                if (hb2 != null && hb2 instanceof hb) {
                    bkz.e(this.abr);
                } else {
                    dkh.c(4, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : Nothing is selected, or wrong type of object!");
                }
            } else if (!(component.equals(bkz.q(this.abr)) || component.equals(bkz.r(this.abr).getList()) || component.equals(bkz.s(this.abr).getList()))) {
                if (component.equals(bkz.t(this.abr)) || component.equals(bkz.t(this.abr).getTableHeader())) {
                    bkz.u(this.abr).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                    int n4 = bkz.t(this.abr).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    if (n4 != -1) {
                        bkz.t(this.abr).setRowSelectionInterval(n4, n4);
                    }
                } else if (component.equals(bkz.v(this.abr))) {
                    bkz.w(this.abr).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
                    int n5 = bkz.v(this.abr).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                    bkz.v(this.abr).setRowSelectionInterval(n5, n5);
                }
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2) {
            Component component = (Component)mouseEvent.getSource();
            if (component.equals(bkz.q(this.abr))) {
                int n6 = bkz.q(this.abr).getSelectedRow();
                bfq bfq2 = ((hsi)bkz.q(this.abr).getModel()).dk(n6);
                String string = null;
                if (bfq2 != null) {
                    string = bfq2.Lv();
                    bkz.b(this.abr, string);
                }
            } else if (!component.equals(bkz.s(this.abr).getList())) {
                if (component.equals(bkz.n(this.abr))) {
                    dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : LALALALLAA");
                    int n7 = bkz.n(this.abr).getSelectedRow();
                    hsb hsb2 = ((bbu)bkz.n(this.abr).getModel()).gQ(n7);
                    if (!s && hsb2 == null) {
                        throw new AssertionError();
                    }
                    hnn hnn2 = new hnn(bkz.h(this.abr), "Transition [" + hsb2.getName() + "]", bkz.c(this.abr), hsb2);
                    bkz.h(this.abr).aVC().add(hnn2);
                    hnn2.setVisible(true);
                } else if (component.equals(bkz.p(this.abr))) {
                    hb hb3 = null;
                    hb hb4 = bkz.p(this.abr).bTb();
                    if (hb4 != null && hb4 instanceof hb) {
                        hb3 = hb4;
                        ghw ghw2 = new ghw(bkz.h(this.abr), hb3, bkz.c(this.abr));
                        bkz.h(this.abr).aVC().add(ghw2);
                        ghw2.setVisible(true);
                    } else {
                        dkh.c(4, "spenefett.worldbuilder.gui.component.animation.create.SFMouseHandler", "mousePressed() : Nothing is selected, or wrong type of object!");
                    }
                } else if (component.equals(bkz.t(this.abr))) {
                    int n8 = bkz.t(this.abr).getSelectedRow();
                    if (n8 != -1) {
                        cuh cuh2 = ((fjz)bkz.t(this.abr).getModel()).tE(n8);
                        lyb lyb2 = new lyb(cuh2);
                        bkz.h(this.abr).aVC().add(lyb2);
                        lyb2.setVisible(true);
                    }
                } else if (component.equals(bkz.r(this.abr).getList())) {
                    dqc dqc2 = (dqc)bkz.r(this.abr).getList().getSelectedValue();
                    if (dqc2 != null) {
                        kfs kfs2 = new kfs(bkz.c(this.abr), dqc2);
                        kfs2.a(bkz.h(this.abr));
                        bkz.h(this.abr).aVC().add(kfs2);
                        kfs2.setVisible(true);
                    }
                } else if (component.equals(bkz.v(this.abr))) {
                    int n9 = bkz.v(this.abr).getRowCount();
                    fyc[] fycArray = new fyc[n9];
                    for (int i2 = 0; i2 < n9; ++i2) {
                        fycArray[i2] = ((jkw)bkz.v(this.abr).getModel()).Fu(i2);
                    }
                    bgb bgb2 = new bgb(bkz.h(this.abr), "Tracks", bkz.c(this.abr).getGUID(), fycArray);
                    bkz.h(this.abr).aVC().add(bgb2);
                    bgb2.setVisible(true);
                }
            }
        }
    }

    static {
        s = !bkz.class.desiredAssertionStatus();
    }
}

