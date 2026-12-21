// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class fjz
extends ggy {
    private List akp = null;
    private final String[] akq = new String[]{"Set Name", "Type", "TimePerUnit"};
    private final int akr = this.akq.length;

    public fjz() {
    }

    public fjz(List list) {
        this.akp = list;
    }

    public void aq(List list) {
        this.akp = list;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            case 1: {
                return Integer.class;
            }
            case 2: {
                return Double.class;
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

    public void c(cuh cuh2) {
        this.akp.add(cuh2);
        this.fireTableDataChanged();
    }

    public cuh tE(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        if (n3 < this.akp.size()) {
            cuh cuh2 = (cuh)this.akp.get(n3);
            return cuh2;
        }
        return null;
    }

    public boolean dl(int n2) {
        cuh cuh2 = this.tE(n2);
        if (cuh2 != null) {
            this.akp.remove(cuh2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        cuh cuh2 = this.tE(n2);
        if (cuh2 != null) {
            switch (n3) {
                case 0: {
                    return cuh2.Lv();
                }
                case 1: {
                    return new Integer(cuh2.Ib());
                }
                case 2: {
                    return new Double(cuh2.Id());
                }
            }
            dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Ops?");
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

