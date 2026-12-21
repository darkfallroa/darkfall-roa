// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public class px
extends ggy {
    public px(Vector vector, Vector vector2) {
        this.setDataVector(vector, vector2);
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            default: 
        }
        return String.class;
    }

    @Override
    public void setValueAt(Object object, int n2, int n3) {
        dkh.c(0, this.getClass().getSimpleName(), "setValueAt() : Set value [" + object + "] at Row[" + n2 + "] and column [" + n3 + "]");
        dsy dsy2 = this.bK(n2);
        if (dsy2 instanceof efr) {
            efr efr2 = (efr)dsy2;
            try {
                efr2.cL(Float.parseFloat((String)object));
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, this.getClass().getSimpleName(), "setValueAt() : Number is invalid!");
            }
        } else if (dsy2 instanceof exf) {
            exf exf2 = (exf)dsy2;
            try {
                exf2.hL(Boolean.parseBoolean((String)object));
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, this.getClass().getSimpleName(), "setValueAt() : Boolean attrib is invalid!");
            }
        } else if (dsy2 instanceof eme) {
            eme eme2 = (eme)dsy2;
            eme2.ib((String)object);
        } else if (dsy2 instanceof bka) {
            bka bka2 = (bka)dsy2;
            try {
                bka2.cL(Float.parseFloat((String)object));
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, this.getClass().getSimpleName(), "setValueAt() : Number is invalid!");
            }
        }
    }

    @Override
    public void c(int n2, boolean bl2) {
        if (this.hnt == null) {
            this.hnt = new bkx(this);
        }
        this.hnt.k(n2, bl2);
        this.fireTableDataChanged();
    }

    @Override
    public boolean isCellEditable(int n2, int n3) {
        return n3 == 1;
    }

    public dsy bK(int n2) {
        int n3 = n2;
        if (this.hns != null && this.hns.length > n2) {
            n3 = this.hns[n2];
        }
        if (n3 < 0 || n3 >= this.dataVector.size()) {
            return null;
        }
        return (dsy)this.dataVector.get(n3);
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        dsy dsy2 = this.bK(n2);
        if (dsy2 == null) {
            return "Refresh table!";
        }
        switch (n3) {
            case 0: {
                return dsy2.getName();
            }
            case 1: {
                Object object = dsy2.getValue();
                if (object != null) {
                    return dsy2.getValue().toString();
                }
                return "null!";
            }
            case 2: {
                return new Integer(dsy2.getType()).toString();
            }
            case 3: {
                return new Integer(dsy2.getDataType()).toString();
            }
            case 4: {
                return dsy2.auq().toString();
            }
        }
        dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Ops?");
        return null;
    }
}

