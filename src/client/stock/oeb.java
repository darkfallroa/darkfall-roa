// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class oeb
extends olb {
    private List ahy = null;
    private final String[] bwwh = new String[]{"Set Name", "Type", "TimePerUnit"};
    private final int bwwi = this.bwwh.length;

    public oeb() {
    }

    public oeb(List list) {
        this.ahy = list;
    }

    public void afy(List list) {
        this.ahy = list;
    }

    public Class getColumnClass(int n) {
        switch (n) {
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
        return this.bwwi;
    }

    public void aac(nmu nmu2) {
        this.ahy.add(nmu2);
        this.fireTableDataChanged();
    }

    public nmu ecg(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        if (n2 < this.ahy.size()) {
            nmu nmu2 = (nmu)this.ahy.get(n2);
            return nmu2;
        }
        return null;
    }

    public boolean ecd(int n) {
        nmu nmu2 = this.ecg(n);
        if (nmu2 != null) {
            this.ahy.remove(nmu2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        nmu nmu2 = this.ecg(n);
        if (nmu2 != null) {
            switch (n2) {
                case 0: {
                    return nmu2.ral();
                }
                case 1: {
                    return new Integer(nmu2.qzr());
                }
                case 2: {
                    return new Double(nmu2.qzs());
                }
            }
            nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n) {
        return this.bwwh[n];
    }
}

