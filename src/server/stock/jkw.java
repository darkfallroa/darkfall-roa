// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class jkw
extends ggy {
    private List akp = null;
    private final String[] akq = new String[]{"Nr (ID)", "SetNr", "Speed", "Weight", "Position", "Priority", "Enabled"};
    private final int akr = this.akq.length;

    public jkw() {
    }

    public jkw(List list) {
        this.akp = list;
    }

    public void bb(List list) {
        this.akp = list;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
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

    public void e(fyc fyc2) {
        this.akp.add(fyc2);
        this.fireTableDataChanged();
    }

    public fyc Fu(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        if (n3 < this.akp.size()) {
            fyc fyc2 = (fyc)this.akp.get(n3);
            return fyc2;
        }
        return null;
    }

    public boolean dl(int n2) {
        fyc fyc2 = this.Fu(n2);
        if (fyc2 != null) {
            this.akp.remove(fyc2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        fyc fyc2 = this.Fu(n2);
        if (fyc2 != null) {
            switch (n3) {
                case 0: {
                    return new Integer(fyc2.dN());
                }
                case 1: {
                    return fyc2.Lv();
                }
                case 2: {
                    return new Float(fyc2.dP());
                }
                case 3: {
                    return new Float(fyc2.dQ());
                }
                case 4: {
                    return new Double(fyc2.dR());
                }
                case 5: {
                    return new Integer(fyc2.dL());
                }
                case 6: {
                    return new Boolean(fyc2.dO());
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

