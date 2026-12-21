// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

class pvj
implements TableCellRenderer {
    pvj(pvh pvh2) {
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        dxg dxg2 = ((pvp)jTable.getModel()).edz(n);
        JCheckBox jCheckBox = null;
        if (n2 == 4) {
            jCheckBox = (JCheckBox)pvh.cbqa.get(dxg2.getGUID());
            if (jCheckBox == null) {
                jCheckBox = new JCheckBox("");
                jCheckBox.setSelected(true);
                pvh.cbqa.put(dxg2.getGUID(), jCheckBox);
            }
        } else if (n2 == 5 && (jCheckBox = (JCheckBox)pvh.cbqb.get(dxg2.getGUID())) == null) {
            jCheckBox = new JCheckBox("");
            jCheckBox.setSelected(false);
            pvh.cbqb.put(dxg2.getGUID(), jCheckBox);
        }
        return jCheckBox;
    }
}

