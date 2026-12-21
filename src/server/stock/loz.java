// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class loz
extends ggy {
    private dkh Ua = dkh.aqz();
    private String[] akq = new String[]{"Name"};
    private int akr = this.akq.length;
    private List abN = null;

    public loz() {
    }

    public loz(List list) {
        this.abN = list;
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
        if (this.abN != null) {
            return this.abN.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.akr;
    }

    public String Ly(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        String string = (String)this.abN.get(n3);
        return string;
    }

    public boolean dl(int n2) {
        String string = this.Ly(n2);
        if (string != null) {
            this.abN.remove(string);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        String string = this.Ly(n2);
        switch (n3) {
            case 0: {
                return string;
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

