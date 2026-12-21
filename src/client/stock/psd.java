// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

class psd
extends DefaultTableModel {
    Class[] bzfa;
    boolean[] bymx;
    final /* synthetic */ psb cblc;

    psd(psb psb2, Object[][] objectArray, Object[] objectArray2) {
        this.cblc = psb2;
        super(objectArray, objectArray2);
        this.bzfa = new Class[]{Object.class, Integer.class, Integer.class};
        this.bymx = new boolean[]{false, true, true};
    }

    public Class getColumnClass(int n) {
        return this.bzfa[n];
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        return this.bymx[n2];
    }
}

