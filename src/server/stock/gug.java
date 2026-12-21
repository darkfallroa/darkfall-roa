// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.AbstractTableModel;

class gug
extends AbstractTableModel {
    final /* synthetic */ awf apo;

    private gug(awf awf2) {
        this.apo = awf2;
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public int getRowCount() {
        return awf.b(this.apo).size();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Object getValueAt(int n2, int n3) {
        kof kof2;
        kof kof3 = kof2 = (kof)awf.b(this.apo).get(n2);
        synchronized (kof3) {
            if (n3 == 0) {
                return kof2.getGUID().getObjectGUID();
            }
            if (n3 == 1) {
                return awf.g(kof2);
            }
            if (n3 == 2) {
                return kof2.getGUID().getObjectSpaceGUID();
            }
            if (n3 == 3) {
                if (kof2.getObjectType() > kiv.kxa.length) {
                    dkh.c(4, this.getClass().getSimpleName(), "getValueAt() WrongObjectType [" + kof2.getObjectType() + "] for Object [" + kof2 + "]");
                    return "INVALID TYPE = " + kof2.getObjectType();
                }
                return kiv.kxa[kof2.getObjectType()];
            }
        }
        return "";
    }

    /* synthetic */ gug(awf awf2, kkm kkm2) {
        this(awf2);
    }
}

