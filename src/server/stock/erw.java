// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class erw
extends DefaultTableModel {
    Class[] epM;
    final /* synthetic */ gmt fzf;

    erw(gmt gmt2, Object[][] objectArray, Object[] objectArray2) {
        this.fzf = gmt2;
        super(objectArray, objectArray2);
        this.epM = new Class[]{String.class};
    }

    public Class getColumnClass(int n2) {
        return this.epM[n2];
    }
}

