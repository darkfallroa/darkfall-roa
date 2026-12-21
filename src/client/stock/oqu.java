// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.table.AbstractTableModel;
import spenefett.gamelogic.framework.object.SFObject;

class oqu
extends AbstractTableModel {
    final /* synthetic */ oqq byin;

    oqu(oqq oqq2) {
        this.byin = oqq2;
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public int getRowCount() {
        return this.byin.bjhm.size();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public Object getValueAt(int n, int n2) {
        SFObject sFObject;
        SFObject sFObject2 = sFObject = (SFObject)this.byin.bjhm.get(n);
        synchronized (sFObject2) {
            if (n2 == 0) {
                return sFObject.getGUID().getObjectGUID();
            }
            if (n2 == 1) {
                return oqq.aaw(sFObject);
            }
            if (n2 == 2) {
                return sFObject.getGUID().getObjectSpaceGUID();
            }
            if (n2 == 3) {
                if (sFObject.getObjectType() > bbi.hxo.length) {
                    nhv.aav(4, this.getClass().getSimpleName(), "getValueAt() WrongObjectType [" + sFObject.getObjectType() + "] for Object [" + String.valueOf(sFObject) + "]");
                    return "INVALID TYPE = " + sFObject.getObjectType();
                }
                return bbi.hxo[sFObject.getObjectType()];
            }
        }
        return "";
    }
}

