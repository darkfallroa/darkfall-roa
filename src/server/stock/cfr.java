// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cfr
extends ggy {
    private List akp = null;
    private final String[] akq = new String[]{"Name", "ID", "Partial", "Loop", "Duration", "Stop @Pos", "Disable Partial", "Fallback", "SetName"};
    private int[] dCp = new int[]{180, 40, 40, 40, 55, 75, 86, 60, 180};
    private final int akr = this.akq.length;

    public cfr() {
        if (this.akq.length != this.dCp.length) assert (false) : "Column count must be the same as columwidth count! ";
    }

    public cfr(List list) {
        this.akp = list;
    }

    public void V(List list) {
        this.akp = list;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            case 1: {
                return Integer.class;
            }
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 7: {
                return Boolean.class;
            }
            case 4: {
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

    public void c(hb hb2) {
        this.akp.add(hb2);
        this.fireTableDataChanged();
    }

    public hb ln(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        if (n3 < this.akp.size()) {
            hb hb2 = (hb)this.akp.get(n3);
            return hb2;
        }
        dkh.c(5, this.getClass().getSimpleName(), "getObjectAt() : Could not find Object at Row[" + n2 + "], rowIndex[" + n3 + "]");
        return null;
    }

    public boolean dl(int n2) {
        hb hb2 = this.ln(n2);
        if (hb2 != null) {
            this.akp.remove(hb2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        hb hb2 = this.ln(n2);
        if (hb2 != null) {
            switch (n3) {
                case 0: {
                    return byg.ku(hb2.fk() & 0xFFFF);
                }
                case 1: {
                    return new Integer(hb2.fk());
                }
                case 2: {
                    return hb2.isPartial();
                }
                case 3: {
                    return hb2.isLooping();
                }
                case 4: {
                    return new Float(hb2.fl());
                }
                case 5: {
                    return hb2.fs();
                }
                case 6: {
                    return hb2.fn();
                }
                case 7: {
                    return hb2.fv();
                }
                case 8: {
                    return hb2.getSetName();
                }
            }
            dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Ops?");
            return null;
        }
        switch (n3) {
            case 0: {
                return "[UKNOWN STATE]";
            }
        }
        dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }

    public int[] adg() {
        return this.dCp;
    }
}

