// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

public class olb
extends DefaultTableModel {
    protected int[] bxms;
    protected olc bxmt;
    protected int bxmu = 0;
    protected boolean bxmv = false;

    @Override
    public Object getValueAt(int n, int n2) {
        int n3 = n;
        if (this.bxms != null) {
            n3 = this.bxms[n];
        }
        return super.getValueAt(n3, n2);
    }

    @Override
    public void setValueAt(Object object, int n, int n2) {
        int n3 = n;
        if (this.bxms != null) {
            n3 = this.bxms[n];
        }
        super.setValueAt(object, n3, n2);
    }

    public void tmn() {
        this.acc(this.bxmu, this.bxmv);
    }

    public void acc(int n, boolean bl) {
        this.bxmu = n;
        this.bxmv = bl;
        if (this.bxmt == null) {
            this.bxmt = new olc(this);
        }
        this.bxmt.acd(n, bl);
        this.fireTableDataChanged();
    }

    public int[] tmo() {
        int n = this.getRowCount();
        if (this.bxms != null && this.bxms.length == n) {
            return this.bxms;
        }
        this.bxms = new int[n];
        for (int i = 0; i < n; ++i) {
            this.bxms[i] = i;
        }
        return this.bxms;
    }
}

