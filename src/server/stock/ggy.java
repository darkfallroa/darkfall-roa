// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.DefaultTableModel;

public class ggy
extends DefaultTableModel {
    protected int[] hns;
    protected bkx hnt;
    protected int hnu = 0;
    protected boolean hnv = false;

    @Override
    public Object getValueAt(int n2, int n3) {
        int n4 = n2;
        if (this.hns != null) {
            n4 = this.hns[n2];
        }
        return super.getValueAt(n4, n3);
    }

    @Override
    public void setValueAt(Object object, int n2, int n3) {
        int n4 = n2;
        if (this.hns != null) {
            n4 = this.hns[n2];
        }
        super.setValueAt(object, n4, n3);
    }

    public void bea() {
        this.c(this.hnu, this.hnv);
    }

    public void c(int n2, boolean bl2) {
        this.hnu = n2;
        this.hnv = bl2;
        if (this.hnt == null) {
            this.hnt = new bkx(this);
        }
        this.hnt.k(n2, bl2);
        this.fireTableDataChanged();
    }

    public int[] beb() {
        int n2 = this.getRowCount();
        if (this.hns != null && this.hns.length == n2) {
            return this.hns;
        }
        this.hns = new int[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.hns[i2] = i2;
        }
        return this.hns;
    }
}

