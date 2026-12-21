// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public class pec
extends olb {
    public pec(Vector vector, Vector vector2) {
        this.setDataVector(vector, vector2);
    }

    public Class getColumnClass(int n) {
        switch (n) {
            default: 
        }
        return String.class;
    }

    @Override
    public void setValueAt(Object object, int n, int n2) {
        nhv.aav(0, this.getClass().getSimpleName(), "setValueAt() : Set value [" + String.valueOf(object) + "] at Row[" + n + "] and column [" + n2 + "]");
        afm afm2 = this.edh(n);
        if (afm2 instanceof afu) {
            afu afu2 = (afu)afm2;
            try {
                afu2.aak(Float.parseFloat((String)object));
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "setValueAt() : Number is invalid!");
            }
        } else if (afm2 instanceof afs) {
            afs afs2 = (afs)afm2;
            try {
                afs2.acc(Boolean.parseBoolean((String)object));
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "setValueAt() : Boolean attrib is invalid!");
            }
        } else if (afm2 instanceof agi) {
            agi agi2 = (agi)afm2;
            agi2.ach((String)object);
        } else if (afm2 instanceof aga) {
            aga aga2 = (aga)afm2;
            try {
                aga2.aak(Float.parseFloat((String)object));
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "setValueAt() : Number is invalid!");
            }
        }
    }

    @Override
    public void acc(int n, boolean bl) {
        if (this.bxmt == null) {
            this.bxmt = new olc(this);
        }
        this.bxmt.acd(n, bl);
        this.fireTableDataChanged();
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        return n2 == 1;
    }

    public afm edh(int n) {
        int n2 = n;
        if (this.bxms != null && this.bxms.length > n) {
            n2 = this.bxms[n];
        }
        if (n2 < 0 || n2 >= this.dataVector.size()) {
            return null;
        }
        return (afm)this.dataVector.get(n2);
    }

    @Override
    public Object getValueAt(int n, int n2) {
        afm afm2 = this.edh(n);
        if (afm2 == null) {
            return "Refresh table!";
        }
        switch (n2) {
            case 0: {
                return afm2.anh();
            }
            case 1: {
                Object object = afm2.anl();
                if (object != null) {
                    return afm2.anl().toString();
                }
                return "null!";
            }
            case 2: {
                return Integer.valueOf(afm2.getType()).toString();
            }
            case 3: {
                return Integer.valueOf(afm2.ane()).toString();
            }
            case 4: {
                return afm2.ani().toString();
            }
        }
        nhv.aav(4, this.getClass().getName(), "Default case for Type[" + n2 + "] called. Ops?");
        return null;
    }
}

