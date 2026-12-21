// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class psh
extends DefaultTableModel {
    Class[] bzfa;
    boolean[] bymx;
    final /* synthetic */ psb cblg;

    psh(psb psb2, Object[][] objectArray, Object[] objectArray2) {
        this.cblg = psb2;
        super(objectArray, objectArray2);
        this.bzfa = new Class[]{Object.class, Float.class};
        this.bymx = new boolean[]{false, false};
    }

    public Class getColumnClass(int n) {
        return this.bzfa[n];
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        return this.bymx[n2];
    }
}

