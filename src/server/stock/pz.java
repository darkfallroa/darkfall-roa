// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JCheckBox;
import javax.swing.JComponent;

class pz
extends MouseAdapter {
    final /* synthetic */ zv Lc;

    pz(zv zv2) {
        this.Lc = zv2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Object object;
        Object object2;
        int n2;
        Object object3;
        Point point = new Point(mouseEvent.getX(), mouseEvent.getY());
        int n3 = zv.a(this.Lc).columnAtPoint(point);
        int n4 = zv.a(this.Lc).rowAtPoint(point);
        if (mouseEvent.getModifiers() == 4) {
            zv.c(this.Lc).show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            object3 = (Component)mouseEvent.getSource();
            if (object3.equals(zv.a(this.Lc))) {
                n2 = zv.a(this.Lc).rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                if (!zv.a(this.Lc).isRowSelected(n2)) {
                    zv.a(this.Lc).setRowSelectionInterval(n2, n2);
                    zv.a(this.Lc, true);
                }
            } else {
                dkh.c(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && n3 != 4 && n3 != 5) {
            object3 = (Component)mouseEvent.getSource();
            if (object3.equals(zv.a(this.Lc))) {
                n2 = zv.a(this.Lc).getSelectedRow();
                object2 = ((gha)zv.a(this.Lc).getModel()).wd(n2);
                object = new bqa(((guv)object2).bky(), ((kof)object2).getObjectDescriptionFilename(), ((kof)object2).getGUID());
                ((bqa)object).a(zv.d(this.Lc));
                ((Component)object).setLocation(0, 438);
                this.Lc.getDesktopPane().add((Component)object);
                ((JComponent)object).setVisible(true);
            } else {
                dkh.c(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        }
        if (mouseEvent.getModifiers() == 16 && (mouseEvent.getClickCount() == 1 || n3 == 4 || n3 == 5)) {
            object3 = zv.a(this.Lc).getSelectedRows();
            Boolean bl2 = null;
            object2 = null;
            if (n4 != -1) {
                object = ((gha)zv.a(this.Lc).getModel()).wd(n4);
                JCheckBox jCheckBox = (JCheckBox)zv.qW().get(((kof)object).getGUID());
                if (jCheckBox != null) {
                    bl2 = !jCheckBox.isSelected();
                }
                if ((jCheckBox = (JCheckBox)zv.qX().get(((kof)object).getGUID())) != null) {
                    object2 = !jCheckBox.isSelected();
                }
            }
            for (int i2 = 0; i2 < ((Object)object3).length; ++i2) {
                JCheckBox jCheckBox;
                guv guv2;
                Object object4 = object3[i2];
                if (n3 == 4 && object4 != -1) {
                    guv2 = ((gha)zv.a(this.Lc).getModel()).wd((int)object4);
                    jCheckBox = (JCheckBox)zv.qW().get(guv2.getGUID());
                    if (jCheckBox != null) {
                        if (bl2 == null) {
                            bl2 = !jCheckBox.isSelected();
                        }
                        jCheckBox.setSelected(bl2);
                        for (kof kof2 : guv2.bky()) {
                            if (!(kof2 instanceof izh)) continue;
                            izh izh2 = (izh)kof2;
                            izh2.setVisible(bl2);
                        }
                    }
                }
                if (n3 != 5 || object4 == -1) continue;
                guv2 = ((gha)zv.a(this.Lc).getModel()).wd((int)object4);
                jCheckBox = (JCheckBox)zv.qX().get(guv2.getGUID());
                if (jCheckBox == null) continue;
                if (object2 == null) {
                    object2 = !jCheckBox.isSelected();
                }
                jCheckBox.setSelected((Boolean)object2);
            }
            zv.e(this.Lc);
            zv.a(this.Lc, true);
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if ((mouseEvent.getModifiers() & 0x10) == 16 && mouseEvent.getClickCount() == 1) {
            zv.b(this.Lc);
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "mouseClicked() : Modifies = " + mouseEvent.getModifiers());
        }
    }
}

