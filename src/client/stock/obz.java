// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class obz
extends olb {
    private List ahy = null;
    private final String[] bwqu = new String[]{"SFAS SFFile Table. Drag&Drop Files here to use when converting animation."};
    private final int bwqv = this.bwqu.length;

    public obz() {
    }

    public obz(List list) {
        this.ahy = list;
    }

    public void clear() {
        this.ahy.clear();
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
        return this.bwqv;
    }

    public void bvq(String string) {
        this.ahy.add(string);
        this.fireTableDataChanged();
    }

    public String ece(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        if (n2 < this.ahy.size()) {
            return (String)this.ahy.get(n2);
        }
        return null;
    }

    public boolean ecd(int n) {
        String string = this.ece(n);
        if (string != null) {
            this.ahy.remove(string);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        String string = this.ece(n);
        if (string != null) {
            switch (n2) {
                case 0: {
                    return string;
                }
            }
            nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n) {
        return this.bwqu[n];
    }
}

