// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class pmt
extends olb {
    private nhv ajf = nhv.sgx();
    private String[] bwol = new String[]{"Name"};
    private int bwom = this.bwol.length;
    private List acoe = null;

    public pmt() {
    }

    public pmt(List list) {
        this.acoe = list;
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
        if (this.acoe != null) {
            return this.acoe.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.bwom;
    }

    public String ece(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        String string = (String)this.acoe.get(n2);
        return string;
    }

    public boolean ecd(int n) {
        String string = this.ece(n);
        if (string != null) {
            this.acoe.remove(string);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        String string = this.ece(n);
        switch (n2) {
            case 0: {
                return string;
            }
        }
        nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n) {
        return this.bwol[n];
    }
}

