// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class gha
extends ggy {
    dkh Ua = dkh.aqz();
    Map aFv = null;
    String[] akq = new String[]{"Filename", "Type", "GUID", "Objects", "Visible", "Locked"};
    public static final int[] hnJ = new int[]{240, 80, 50, 50, 50, 50};
    private int akr = this.akq.length;

    public gha() {
    }

    public gha(Map map2) {
        this.aFv = map2;
    }

    public Class getColumnClass(int n2) {
        switch (n2) {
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
    public boolean isCellEditable(int n2, int n3) {
        switch (n3) {
            default: 
        }
        return false;
    }

    @Override
    public int getRowCount() {
        if (this.aFv != null) {
            return this.aFv.size();
        }
        return 0;
    }

    @Override
    public int getColumnCount() {
        return this.akr;
    }

    public void a(izh izh2) {
        System.out.println("SFObjectTableModel: Adding Object!");
        assert (false);
    }

    public guv wd(int n2) {
        int n3 = n2;
        if (this.hns != null && n2 < this.hns.length) {
            n3 = this.hns[n2];
        }
        guv guv22 = null;
        int n4 = 0;
        for (guv guv22 : this.aFv.values()) {
            if (n3 == n4) break;
            ++n4;
        }
        return guv22;
    }

    public boolean dl(int n2) {
        guv guv2 = this.wd(n2);
        if (guv2 != null) {
            this.aFv.remove(guv2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        guv guv2 = this.wd(n2);
        if (guv2 == null) {
            return "invalid object";
        }
        switch (n3) {
            case 0: {
                return guv2.getObjectDescriptionFilename();
            }
            case 1: {
                return kcy.GG(guv2.bkB());
            }
            case 2: {
                return new Integer(guv2.getGUID().getObjectSpaceGUID());
            }
            case 3: {
                return new Integer(guv2.bky().size());
            }
            case 4: {
                return zv.aB(guv2.getGUID());
            }
            case 5: {
                return zv.aA(guv2.getGUID());
            }
        }
        dkh.c(4, this.getClass().getName(), "Default case called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }
}

