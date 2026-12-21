// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

class oce
extends DefaultTableCellRenderer {
    final /* synthetic */ ocd bwqz;

    oce(ocd ocd2) {
        this.bwqz = ocd2;
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl, boolean bl2, int n, int n2) {
        if (n2 == 0) {
            if (object instanceof JCheckBox) {
                JCheckBox jCheckBox = (JCheckBox)object;
                return jCheckBox;
            }
            if (object instanceof Boolean) {
                nhv.aav(5, ".getTableCellRendererComponent()", "boolean... madness!");
            }
        }
        return super.getTableCellRendererComponent(jTable, object, bl, bl2, n, n2);
    }
}

