// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;

public class plu
extends olb {
    nhv ajf = nhv.sgx();
    bps caom = null;
    String[] bwol = new String[]{"GUID", "Type", "Filename", "ObjectName"};
    private int bwom = this.bwol.length;
    private int beq = 0;
    private int caow = 0;
    private int caox = 0;

    public plu() {
    }

    public plu(bps bps2) {
        this.caom = bps2;
    }

    public Class getColumnClass(int n) {
        switch (n) {
            case 0: {
                return Integer.class;
            }
        }
        return String.class;
    }

    @Override
    public boolean isCellEditable(int n, int n2) {
        switch (n2) {
            default: 
        }
        return false;
    }

    @Override
    public int getRowCount() {
        if (this.caom != null) {
            return this.caom.esm().size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.bwom;
    }

    public void aae(duw duw2) {
        System.out.println("SFObjectTableModel: Adding Object!");
    }

    public SFObject edq(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        SFObject sFObject = (SFObject)this.caom.esm().get(n2);
        return sFObject;
    }

    public boolean ecd(int n) {
        SFObject sFObject = this.edq(n);
        if (sFObject != null) {
            this.caom.esm().remove(sFObject);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        SFObject sFObject = this.edq(n);
        switch (n2) {
            case 0: {
                return new Integer(sFObject.getGUID().getObjectGUID());
            }
            case 1: {
                return bbi.hxo[sFObject.getObjectType()];
            }
            case 2: {
                return sFObject.getObjectDescriptionFilename();
            }
            case 3: {
                return "No Name";
            }
        }
        return null;
    }

    @Override
    public String getColumnName(int n) {
        return this.bwol[n];
    }
}

