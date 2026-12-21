// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class prd
extends olb {
    private nhv ajf = nhv.sgx();
    private List ahy = null;
    private final String[] cbdc = new String[]{"Filename"};
    private final int cbdd = this.cbdc.length;

    public prd() {
    }

    public prd(List list) {
        this.ahy = list;
    }

    public Class getColumnClass(int n) {
        switch (n) {
            default: 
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
        return this.cbdd;
    }

    public void acc(lqo lqo2) {
        this.ahy.add(lqo2);
        this.fireTableDataChanged();
    }

    public lqo edv(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length && n >= 0) {
            n2 = this.bxms[n];
        }
        lqo lqo2 = null;
        if (n2 >= 0 && n2 < this.ahy.size()) {
            lqo2 = (lqo)this.ahy.get(n2);
        }
        return lqo2;
    }

    public boolean ecd(int n) {
        lqo lqo2 = this.edv(n);
        if (lqo2 != null) {
            this.ahy.remove(lqo2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        lqo lqo2 = this.edv(n);
        if (lqo2 == null) {
            return "Refresh table!";
        }
        switch (n2) {
            case 0: {
                return lqo2.getName();
            }
        }
        nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n) {
        return this.cbdc[n];
    }
}

