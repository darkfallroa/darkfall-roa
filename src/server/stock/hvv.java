// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class hvv
extends ggy {
    private dkh Ua = dkh.aqz();
    private List akp = null;
    private final String[] akq = new String[]{"Filename"};
    private final int akr = this.akq.length;

    public hvv() {
    }

    public hvv(List list) {
        this.akp = list;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            default: 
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

    public void ad(jtz jtz2) {
        this.akp.add(jtz2);
        this.fireTableDataChanged();
    }

    public jtz Bd(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length && n2 >= 0) {
            n3 = this.hns[n2];
        }
        jtz jtz2 = null;
        if (n3 >= 0 && n3 < this.akp.size()) {
            jtz2 = (jtz)this.akp.get(n3);
        }
        return jtz2;
    }

    public boolean dl(int n2) {
        jtz jtz2 = this.Bd(n2);
        if (jtz2 != null) {
            this.akp.remove(jtz2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        jtz jtz2 = this.Bd(n2);
        if (jtz2 == null) {
            return "Refresh table!";
        }
        switch (n3) {
            case 0: {
                return jtz2.getName();
            }
        }
        dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

