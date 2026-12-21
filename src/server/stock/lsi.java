// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class lsi
extends ggy {
    private List akp = null;
    private final String[] akq = new String[]{"SFAS SFFile Table. Drag&Drop Files here to use when converting animation."};
    private final int akr = this.akq.length;

    public lsi() {
    }

    public lsi(List list) {
        this.akp = list;
    }

    public void clear() {
        this.akp.clear();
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

    public void sd(String string) {
        this.akp.add(string);
        this.fireTableDataChanged();
    }

    public String Ly(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        if (n3 < this.akp.size()) {
            return (String)this.akp.get(n3);
        }
        return null;
    }

    public boolean dl(int n2) {
        String string = this.Ly(n2);
        if (string != null) {
            this.akp.remove(string);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        String string = this.Ly(n2);
        if (string != null) {
            switch (n3) {
                case 0: {
                    return string;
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

