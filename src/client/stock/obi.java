// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.List;
import javax.swing.JCheckBox;
import javax.swing.table.AbstractTableModel;

public class obi
extends AbstractTableModel {
    private List ahy = null;
    private final String[] bwol = new String[]{"Bones"};
    private final int bwom = this.bwol.length;

    public obi(List list) {
        this.ahy = list;
    }

    public void acd(int n, String string) {
        if (n >= 0 && n < this.bwol.length) {
            this.bwol[n] = string;
        }
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        switch (n2) {
            case 0: {
                return true;
            }
        }
        return false;
    }

    public void afy(List list) {
        this.ahy = list;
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
        return this.bwom;
    }

    public void aaa(nee nee2) {
        this.ahy.add(nee2);
        this.fireTableDataChanged();
    }

    public nee ecc(int n) {
        int n2 = n;
        nee nee2 = null;
        if (n2 >= 0 && n2 < this.ahy.size()) {
            nee2 = (nee)this.ahy.get(n2);
        }
        return nee2;
    }

    public boolean ecd(int n) {
        nee nee2 = this.ecc(n);
        if (nee2 != null) {
            this.ahy.remove(nee2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        nee nee2 = this.ecc(n);
        if (nee2 == null) {
            return "Refresh table!";
        }
        switch (n2) {
            case 0: {
                JCheckBox jCheckBox = new JCheckBox(nee2.rzg(), nee2.rzf());
                jCheckBox.setBackground(Color.WHITE);
                return jCheckBox;
            }
        }
        return null;
    }

    @Override
    public void setValueAt(Object object, int n, int n2) {
        nee nee2 = this.ecc(n);
        if (nee2 == null) {
            return;
        }
        switch (n2) {
            case 0: {
                if (!(object instanceof Boolean)) break;
                if (nee2.rzf()) {
                    nee2.boy(false);
                } else {
                    nee2.boy(true);
                }
                this.fireTableDataChanged();
                break;
            }
        }
    }

    @Override
    public String getColumnName(int n) {
        return this.bwol[n];
    }
}

