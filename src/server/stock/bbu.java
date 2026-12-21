// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bbu
extends ggy {
    private dkh Ua = dkh.aqz();
    private List akp = null;
    private final String[] akq = new String[]{"Name", "From State", "To State", "Reversable"};
    private final int akr = this.akq.length;
    private jny bwh;

    public bbu() {
    }

    public bbu(List list, jny jny2) {
        this.bwh = jny2;
        this.akp = list;
    }

    public void F(List list) {
        this.akp = list;
    }

    public void b(jny jny2) {
        this.bwh = jny2;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            case 3: {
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

    public void a(hsb hsb2) {
        this.akp.add(hsb2);
        this.fireTableDataChanged();
    }

    public hsb gQ(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        if (n3 < this.akp.size()) {
            hsb hsb2 = (hsb)this.akp.get(n3);
            return hsb2;
        }
        return null;
    }

    public boolean dl(int n2) {
        hsb hsb2 = this.gQ(n2);
        if (hsb2 != null) {
            this.akp.remove(hsb2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        hsb hsb2 = this.gQ(n2);
        if (hsb2 != null) {
            switch (n3) {
                case 0: {
                    return hsb2.getName();
                }
                case 1: {
                    return byg.ku(hsb2.bux());
                }
                case 2: {
                    return byg.ku(hsb2.buy());
                }
                case 3: {
                    return hsb2.buz();
                }
            }
            dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Error?");
            return null;
        }
        return "[null]";
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

