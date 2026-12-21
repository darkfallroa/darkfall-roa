// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

class hbr
extends DefaultTableCellRenderer {
    final /* synthetic */ lmw hRz;

    hbr(lmw lmw2) {
        this.hRz = lmw2;
    }

    @Override
    public Component getTableCellRendererComponent(JTable jTable, Object object, boolean bl2, boolean bl3, int n2, int n3) {
        if (n3 == 0) {
            if (object instanceof JCheckBox) {
                JCheckBox jCheckBox = (JCheckBox)object;
                return jCheckBox;
            }
            if (object instanceof Boolean) {
                dkh.c(5, ".getTableCellRendererComponent()", "boolean... madness!");
            }
        }
        return super.getTableCellRendererComponent(jTable, object, bl2, bl3, n2, n3);
    }
}

