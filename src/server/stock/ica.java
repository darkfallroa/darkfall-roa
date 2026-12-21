// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.List;
import javax.swing.JCheckBox;
import javax.swing.table.AbstractTableModel;

public class ica
extends AbstractTableModel {
    private List akp = null;
    private final String[] akq = new String[]{"Bones"};
    private final int akr = this.akq.length;

    public ica(List list) {
        this.akp = list;
    }

    public void F(int n2, String string) {
        if (n2 >= 0 && n2 < this.akq.length) {
            this.akq[n2] = string;
        }
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        switch (n3) {
            case 0: {
                return true;
            }
        }
        return false;
    }

    public void aq(List list) {
        this.akp = list;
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

    public void a(fnu fnu2) {
        this.akp.add(fnu2);
        this.fireTableDataChanged();
    }

    public fnu BE(int n2) {
        int n3 = n2;
        fnu fnu2 = null;
        if (n3 >= 0 && n3 < this.akp.size()) {
            fnu2 = (fnu)this.akp.get(n3);
        }
        return fnu2;
    }

    public boolean dl(int n2) {
        fnu fnu2 = this.BE(n2);
        if (fnu2 != null) {
            this.akp.remove(fnu2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        fnu fnu2 = this.BE(n2);
        if (fnu2 == null) {
            return "Refresh table!";
        }
        switch (n3) {
            case 0: {
                JCheckBox jCheckBox = new JCheckBox(fnu2.aKr(), fnu2.aRB());
                jCheckBox.setBackground(Color.WHITE);
                return jCheckBox;
            }
        }
        return null;
    }

    @Override
    public void setValueAt(Object object, int n2, int n3) {
        fnu fnu2 = this.BE(n2);
        if (fnu2 == null) {
            return;
        }
        switch (n3) {
            case 0: {
                if (!(object instanceof Boolean)) break;
                if (fnu2.aRB()) {
                    fnu2.iS(false);
                } else {
                    fnu2.iS(true);
                }
                this.fireTableDataChanged();
                break;
            }
        }
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

