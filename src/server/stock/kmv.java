// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class kmv
extends ggy {
    private List akp = null;
    private final String[] akq = new String[]{"Ref. Pose", "This Set's Bones"};
    private final int akr = this.akq.length;

    public kmv() {
    }

    public kmv(List list) {
        this.akp = list;
    }

    public Class getColumnClass(int n2) {
        return String.class;
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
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

    public void a(ehf ehf2) {
        this.akp.add(ehf2);
        this.fireTableDataChanged();
    }

    public ehf HC(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        if (n3 < this.akp.size()) {
            ehf ehf2 = (ehf)this.akp.get(n3);
            return ehf2;
        }
        return null;
    }

    public boolean dl(int n2) {
        ehf ehf2 = this.HC(n2);
        if (ehf2 != null) {
            this.akp.remove(ehf2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        ehf ehf2 = this.HC(n2);
        if (ehf2 != null) {
            switch (n3) {
                case 0: {
                    return ehf2.aCM();
                }
                case 1: {
                    return ehf2.aCN();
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

