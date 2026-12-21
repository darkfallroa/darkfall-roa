// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class ken
implements TableCellRenderer {
    final /* synthetic */ zv Lc;

    ken(zv zv2) {
        this.Lc = zv2;
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        guv guv2 = ((gha)jTable.getModel()).wd(n2);
        JCheckBox jCheckBox = null;
        if (n3 == 4) {
            jCheckBox = (JCheckBox)zv.qW().get(guv2.getGUID());
            if (jCheckBox == null) {
                jCheckBox = new JCheckBox("");
                jCheckBox.setSelected(true);
                zv.qW().put(guv2.getGUID(), jCheckBox);
            }
        } else if (n3 == 5 && (jCheckBox = (JCheckBox)zv.qX().get(guv2.getGUID())) == null) {
            jCheckBox = new JCheckBox("");
            jCheckBox.setSelected(false);
            zv.qX().put(guv2.getGUID(), jCheckBox);
        }
        return jCheckBox;
    }
}

