// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ofh
extends olb {
    private List ahy = null;
    private final String[] bwzr = new String[]{"Name", "ID", "Type", "Duration"};
    private final int bwzs = this.bwzr.length;

    public ofh() {
    }

    public ofh(List list) {
        this.ahy = list;
    }

    public Class getColumnClass(int n) {
        switch (n) {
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
    public boolean isCellEditable(int n, int n2) {
        switch (n2) {
            default: 
        }
        return false;
    }

    @Override
    public int getRowCount() {
        if (this.ahy != null) {
            return this.ahy.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.bwzs;
    }

    public void aab(nnb nnb2) {
        this.ahy.add(nnb2);
        this.fireTableDataChanged();
    }

    public nnb ecf(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        if (n2 < this.ahy.size()) {
            nnb nnb2 = (nnb)this.ahy.get(n2);
            return nnb2;
        }
        return null;
    }

    public boolean ecd(int n) {
        nnb nnb2 = this.ecf(n);
        if (nnb2 != null) {
            this.ahy.remove(nnb2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        nnb nnb2 = this.ecf(n);
        if (nnb2 != null) {
            switch (n2) {
                case 0: {
                    return nnb2.ral();
                }
                case 1: {
                    return new Integer(nnb2.snz());
                }
                case 2: {
                    return new Integer(nnb2.soa());
                }
                case 3: {
                    return new Float(nnb2.getDuration());
                }
            }
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n) {
        return this.bwzr[n];
    }
}

