// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class erl
extends DefaultTableModel {
    Class[] epM;
    final /* synthetic */ exu fyi;

    erl(exu exu2, Object[][] objectArray, Object[] objectArray2) {
        this.fyi = exu2;
        super(objectArray, objectArray2);
        this.epM = new Class[]{String.class, String.class};
    }

    public Class getColumnClass(int n2) {
        return this.epM[n2];
    }
}

