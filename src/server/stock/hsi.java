// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class hsi
extends ggy {
    private List akp = null;
    private final String[] akq = new String[]{"Name", "ID", "Type", "Duration"};
    private final int akr = this.akq.length;

    public hsi() {
    }

    public hsi(List list) {
        this.akp = list;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            case 1: 
            case 2: {
                return Integer.class;
            }
            case 3: {
                return Float.class;
            }
        }
        return String.class;
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        switch (n3) {
            default: 
        }
        return false;
    }

    @Override
    public int getRowCount() {
        if (this.akp != null) {
            return this.akp.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.akr;
    }

    public void a(bfq bfq2) {
        this.akp.add(bfq2);
        this.fireTableDataChanged();
    }

    public bfq dk(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        if (n3 < this.akp.size()) {
            bfq bfq2 = (bfq)this.akp.get(n3);
            return bfq2;
        }
        return null;
    }

    public boolean dl(int n2) {
        bfq bfq2 = this.dk(n2);
        if (bfq2 != null) {
            this.akp.remove(bfq2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        bfq bfq2 = this.dk(n2);
        if (bfq2 != null) {
            switch (n3) {
                case 0: {
                    return bfq2.Lv();
                }
                case 1: {
                    return new Integer(bfq2.Lu());
                }
                case 2: {
                    return new Integer(bfq2.Lw());
                }
                case 3: {
                    return new Float(bfq2.getDuration());
                }
            }
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

