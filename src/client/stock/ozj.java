// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class ozj
extends DefaultTableModel {
    Class[] bzfa;
    final /* synthetic */ ozi bzfg;

    ozj(ozi ozi2, Object[][] objectArray, Object[] objectArray2) {
        this.bzfg = ozi2;
        super(objectArray, objectArray2);
        this.bzfa = new Class[]{String.class, String.class};
    }

    public Class getColumnClass(int n) {
        return this.bzfa[n];
    }
}

