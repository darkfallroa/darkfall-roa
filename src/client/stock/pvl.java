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
import spenefett.gamelogic.framework.object.SFObject;

class pvl
extends MouseAdapter {
    final /* synthetic */ pvh cbqe;

    pvl(pvh pvh2) {
        this.cbqe = pvh2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Object object;
        Object object2;
        Object object3;
        Point point = new Point(mouseEvent.getX(), mouseEvent.getY());
        int n = this.cbqe.cbpy.columnAtPoint(point);
        int n2 = this.cbqe.cbpy.rowAtPoint(point);
        if (mouseEvent.getModifiers() == 4) {
            this.cbqe.cbpu.show(mouseEvent.getComponent(), mouseEvent.getX(), mouseEvent.getY());
            object3 = (Component)mouseEvent.getSource();
            if (object3.equals(this.cbqe.cbpy)) {
                var6_6 = this.cbqe.cbpy.rowAtPoint(new Point(mouseEvent.getX(), mouseEvent.getY()));
                if (!this.cbqe.cbpy.isRowSelected(var6_6)) {
                    this.cbqe.cbpy.setRowSelectionInterval(var6_6, var6_6);
                    this.cbqe.cbpz = true;
                }
            } else {
                nhv.aav(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        } else if (mouseEvent.getModifiers() == 16 && mouseEvent.getClickCount() == 2 && n != 4 && n != 5) {
            object3 = (Component)mouseEvent.getSource();
            if (object3.equals(this.cbqe.cbpy)) {
                var6_6 = this.cbqe.cbpy.getSelectedRow();
                object2 = ((pvp)this.cbqe.cbpy.getModel()).edz(var6_6);
                object = new prf(((dxg)object2).kbr(), ((SFObject)object2).getObjectDescriptionFilename(), ((SFObject)object2).getGUID());
                ((prf)object).aaa(this.cbqe.bwdk);
                ((Component)object).setLocation(0, 438);
                this.cbqe.getDesktopPane().add((Component)object);
                ((JComponent)object).setVisible(true);
            } else {
                nhv.aav(4, this.getClass().getName(), "Selected popup area is not over a JTable");
            }
        }
        if (mouseEvent.getModifiers() == 16 && (mouseEvent.getClickCount() == 1 || n == 4 || n == 5)) {
            object3 = this.cbqe.cbpy.getSelectedRows();
            Boolean bl = null;
            object2 = null;
            if (n2 != -1) {
                object = ((pvp)this.cbqe.cbpy.getModel()).edz(n2);
                JCheckBox jCheckBox = (JCheckBox)pvh.cbqa.get(((SFObject)object).getGUID());
                if (jCheckBox != null) {
                    bl = !jCheckBox.isSelected();
                }
                if ((jCheckBox = (JCheckBox)pvh.cbqb.get(((SFObject)object).getGUID())) != null) {
                    object2 = !jCheckBox.isSelected();
                }
            }
            for (int i = 0; i < ((Object)object3).length; ++i) {
                dxg dxg2;
                JCheckBox jCheckBox;
                Object object4 = object3[i];
                if (n == 4 && object4 != -1 && (jCheckBox = (JCheckBox)pvh.cbqa.get((dxg2 = ((pvp)this.cbqe.cbpy.getModel()).edz((int)object4)).getGUID())) != null) {
                    if (bl == null) {
                        bl = !jCheckBox.isSelected();
                    }
                    jCheckBox.setSelected(bl);
                    for (SFObject sFObject : dxg2.kbr()) {
                        if (!(sFObject instanceof duw)) continue;
                        duw duw2 = (duw)sFObject;
                        duw2.setVisible(bl);
                    }
                }
                if (n != 5 || object4 == -1 || (jCheckBox = (JCheckBox)pvh.cbqb.get((dxg2 = ((pvp)this.cbqe.cbpy.getModel()).edz((int)object4)).getGUID())) == null) continue;
                if (object2 == null) {
                    object2 = !jCheckBox.isSelected();
                }
                jCheckBox.setSelected((Boolean)object2);
            }
            this.cbqe.ufj();
            this.cbqe.cbpz = true;
        }
    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        if ((mouseEvent.getModifiers() & 0x10) == 16 && mouseEvent.getClickCount() == 1) {
            this.cbqe.uce();
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "mouseClicked() : Modifies = " + mouseEvent.getModifiers());
        }
    }
}

