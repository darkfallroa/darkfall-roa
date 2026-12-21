// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ogm
extends olb {
    private List ahy = null;
    private final String[] bxcl = new String[]{"Name", "ID", "Partial", "Loop", "Duration", "Stop @Pos", "Disable Partial", "Fallback", "SetName"};
    private int[] bxcm = new int[]{180, 40, 40, 40, 55, 75, 86, 60, 180};
    private final int bxcn = this.bxcl.length;

    public ogm() {
        if (this.bxcl.length != this.bxcm.length) assert (false) : "Column count must be the same as columwidth count! ";
    }

    public ogm(List list) {
        this.ahy = list;
    }

    public void afz(List list) {
        this.ahy = list;
    }

    public Class getColumnClass(int n) {
        switch (n) {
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
        return this.bxcn;
    }

    public void aae(nnh nnh2) {
        this.ahy.add(nnh2);
        this.fireTableDataChanged();
    }

    public nnh eck(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        if (n2 < this.ahy.size()) {
            nnh nnh2 = (nnh)this.ahy.get(n2);
            return nnh2;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "getObjectAt() : Could not find Object at Row[" + n + "], rowIndex[" + n2 + "]");
        return null;
    }

    public boolean ecd(int n) {
        nnh nnh2 = this.eck(n);
        if (nnh2 != null) {
            this.ahy.remove(nnh2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        nnh nnh2 = this.eck(n);
        if (nnh2 != null) {
            switch (n2) {
                case 0: {
                    return nnk.dzk(nnh2.soi() & 0xFFFF);
                }
                case 1: {
                    return new Integer(nnh2.soi());
                }
                case 2: {
                    return nnh2.soj();
                }
                case 3: {
                    return nnh2.isLooping();
                }
                case 4: {
                    return new Float(nnh2.sok());
                }
                case 5: {
                    return nnh2.sor();
                }
                case 6: {
                    return nnh2.som();
                }
                case 7: {
                    return nnh2.sou();
                }
                case 8: {
                    return nnh2.getSetName();
                }
            }
            nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
            return null;
        }
        switch (n2) {
            case 0: {
                return "[UKNOWN STATE]";
            }
        }
        nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n) {
        return this.bxcl[n];
    }

    public int[] tkf() {
        return this.bxcm;
    }
}

