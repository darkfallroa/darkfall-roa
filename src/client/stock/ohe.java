// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ohe
extends olb {
    private nhv ajf = nhv.sgx();
    private List ahy = null;
    private final String[] bxdt = new String[]{"Name", "From State", "To State", "Reversable"};
    private final int bxdu = this.bxdt.length;
    private nni pma;

    public ohe() {
    }

    public ohe(List list, nni nni2) {
        this.pma = nni2;
        this.ahy = list;
    }

    public void agc(List list) {
        this.ahy = list;
    }

    public void aae(nni nni2) {
        this.pma = nni2;
    }

    public Class getColumnClass(int n) {
        switch (n) {
            case 3: {
                return Boolean.class;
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
        return this.bxdu;
    }

    public void aad(nnn nnn2) {
        this.ahy.add(nnn2);
        this.fireTableDataChanged();
    }

    public nnn ecm(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        if (n2 < this.ahy.size()) {
            nnn nnn2 = (nnn)this.ahy.get(n2);
            return nnn2;
        }
        return null;
    }

    public boolean ecd(int n) {
        nnn nnn2 = this.ecm(n);
        if (nnn2 != null) {
            this.ahy.remove(nnn2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        nnn nnn2 = this.ecm(n);
        if (nnn2 != null) {
            switch (n2) {
                case 0: {
                    return nnn2.getName();
                }
                case 1: {
                    return nnk.dzk(nnn2.spm());
                }
                case 2: {
                    return nnk.dzk(nnn2.spn());
                }
                case 3: {
                    return nnn2.spo();
                }
            }
            nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Error?");
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n) {
        return this.bxdt[n];
    }
}

