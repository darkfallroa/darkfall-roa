// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ogq
extends olb {
    private List ahy = null;
    private final String[] bxcr = new String[]{"Nr (ID)", "SetNr", "Speed", "Weight", "Position", "Priority", "Enabled"};
    private final int bxcs = this.bxcr.length;

    public ogq() {
    }

    public ogq(List list) {
        this.ahy = list;
    }

    public void agb(List list) {
        this.ahy = list;
    }

    public Class getColumnClass(int n) {
        switch (n) {
            case 0: 
            case 5: {
                return Integer.class;
            }
            case 2: 
            case 3: {
                return Float.class;
            }
            case 4: {
                return Double.class;
            }
            case 6: {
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
        return this.bxcs;
    }

    public void aae(nnl nnl2) {
        this.ahy.add(nnl2);
        this.fireTableDataChanged();
    }

    public nnl ecl(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        if (n2 < this.ahy.size()) {
            nnl nnl2 = (nnl)this.ahy.get(n2);
            return nnl2;
        }
        return null;
    }

    public boolean ecd(int n) {
        nnl nnl2 = this.ecl(n);
        if (nnl2 != null) {
            this.ahy.remove(nnl2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        nnl nnl2 = this.ecl(n);
        if (nnl2 != null) {
            switch (n2) {
                case 0: {
                    return new Integer(nnl2.kpp());
                }
                case 1: {
                    return nnl2.ral();
                }
                case 2: {
                    return new Float(nnl2.kps());
                }
                case 3: {
                    return new Float(nnl2.kpt());
                }
                case 4: {
                    return new Double(nnl2.kpu());
                }
                case 5: {
                    return new Integer(nnl2.kpn());
                }
                case 6: {
                    return new Boolean(nnl2.kpr());
                }
            }
            nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n) {
        return this.bxcr[n];
    }
}

