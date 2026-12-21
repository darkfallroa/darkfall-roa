// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ofg
extends olb {
    private List ahy = null;
    private final String[] bwzp = new String[]{"Ref. Pose", "This Set's Bones"};
    private final int bwzq = this.bwzp.length;

    public ofg() {
    }

    public ofg(List list) {
        this.ahy = list;
    }

    public Class getColumnClass(int n) {
        return String.class;
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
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
        return this.bwzq;
    }

    public void aaa(off off2) {
        this.ahy.add(off2);
        this.fireTableDataChanged();
    }

    public off ech(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        if (n2 < this.ahy.size()) {
            off off2 = (off)this.ahy.get(n2);
            return off2;
        }
        return null;
    }

    public boolean ecd(int n) {
        off off2 = this.ech(n);
        if (off2 != null) {
            this.ahy.remove(off2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        off off2 = this.ech(n);
        if (off2 != null) {
            switch (n2) {
                case 0: {
                    return off2.tjr();
                }
                case 1: {
                    return off2.tjs();
                }
            }
            nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n) {
        return this.bwzp[n];
    }
}

