// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class pvp
extends olb {
    nhv ajf = nhv.sgx();
    Map aahb = null;
    String[] bwol = new String[]{"Filename", "Type", "GUID", "Objects", "Visible", "Locked"};
    public static final int[] cbqi = new int[]{240, 80, 50, 50, 50, 50};
    private int bwom = this.bwol.length;

    public pvp() {
    }

    public pvp(Map map2) {
        this.aahb = map2;
    }

    public Class getColumnClass(int n) {
        switch (n) {
            case 2: 
            case 3: {
                return Integer.class;
            }
            case 4: 
            case 5: {
                return Boolean.class;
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
        if (this.aahb != null) {
            return this.aahb.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.bwom;
    }

    public void aae(duw duw2) {
        System.out.println("SFObjectTableModel: Adding Object!");
        assert (false);
    }

    public dxg edz(int n) {
        int n2 = n;
        if (this.bxms != null && n < this.bxms.length) {
            n2 = this.bxms[n];
        }
        dxg dxg22 = null;
        int n3 = 0;
        for (dxg dxg22 : this.aahb.values()) {
            if (n2 == n3) break;
            ++n3;
        }
        return dxg22;
    }

    public boolean ecd(int n) {
        dxg dxg2 = this.edz(n);
        if (dxg2 != null) {
            this.aahb.remove(dxg2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n, int n2) {
        dxg dxg2 = this.edz(n);
        if (dxg2 == null) {
            return "invalid object";
        }
        switch (n2) {
            case 0: {
                return dxg2.getObjectDescriptionFilename();
            }
            case 1: {
                return dxn.cfx(dxg2.kca());
            }
            case 2: {
                return new Integer(dxg2.getGUID().getObjectSpaceGUID());
            }
            case 3: {
                return new Integer(dxg2.kbr().size());
            }
            case 4: {
                return pvh.bnu(dxg2.getGUID());
            }
            case 5: {
                return pvh.bnt(dxg2.getGUID());
            }
        }
        nhv.aav(4, this.getClass().getName(), "Default case called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n) {
        return this.bwol[n];
    }
}

