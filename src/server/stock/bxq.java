// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bxq
extends ggy {
    dkh Ua = dkh.aqz();
    gqn cwO = null;
    String[] akq = new String[]{"GUID", "Type", "Filename", "ObjectName"};
    private int akr = this.akq.length;
    private int czQ = 0;
    private int den = 0;
    private int deo = 0;

    public bxq() {
    }

    public bxq(gqn gqn2) {
        this.cwO = gqn2;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
            case 0: {
                return Integer.class;
            }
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
        if (this.cwO != null) {
            return this.cwO.bih().size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.akr;
    }

    public void a(izh izh2) {
        System.out.println("SFObjectTableModel: Adding Object!");
    }

    public kof gy(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        kof kof2 = (kof)this.cwO.bih().get(n3);
        return kof2;
    }

    public boolean dl(int n2) {
        kof kof2 = this.gy(n2);
        if (kof2 != null) {
            this.cwO.bih().remove(kof2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        kof kof2 = this.gy(n2);
        switch (n3) {
            case 0: {
                return new Integer(kof2.getGUID().getObjectGUID());
            }
            case 1: {
                return kiv.kxa[kof2.getObjectType()];
            }
            case 2: {
                return kof2.getObjectDescriptionFilename();
            }
            case 3: {
                return "No Name";
            }
        }
        return null;
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

