// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class ptr
extends DefaultTableModel {
    Class[] bzfa;
    boolean[] bymx;
    final /* synthetic */ psb cbmx;

    ptr(psb psb2, Object[][] objectArray, Object[] objectArray2) {
        this.cbmx = psb2;
        super(objectArray, objectArray2);
        this.bzfa = new Class[]{String.class, String.class, Object.class, String.class, String.class, Object.class};
        this.bymx = new boolean[]{false, true, true, false, false, true};
    }

    public Class getColumnClass(int n) {
        return this.bzfa[n];
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        return this.bymx[n2];
    }
}

