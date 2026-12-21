// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.util.SFVector3;

public class ayh
extends ggy {
    private ArrayList bpD = null;
    private final String[] akq = new String[]{"GUID", "Filename", "Type", "Tile", "Category"};
    private final int[] bpE = new int[]{50, 280, 80, 50, 70};
    private final int akr = this.akq.length;

    public ayh() {
    }

    public ayh(Collection collection) {
        this.bpD = new ArrayList(collection);
    }

    public void d(Collection collection) {
        this.bpD = new ArrayList(collection);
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
        if (this.bpD != null) {
            return this.bpD.size();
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
        if (this.hns != null && n2 < this.hns.length && n2 >= 0) {
            n3 = this.hns[n2];
        }
        kof kof2 = null;
        if (n3 >= 0 && n3 < this.bpD.size()) {
            kof2 = (kof)this.bpD.get(n3);
        }
        return kof2;
    }

    public boolean dl(int n2) {
        kof kof2 = this.gy(n2);
        if (kof2 != null) {
            this.bpD.remove(kof2);
            this.fireTableDataChanged();
            return true;
        }
        return false;
    }

    @Override
    public Object getValueAt(int n2, int n3) {
        kof kof2 = this.gy(n2);
        if (kof2 == null) {
            return "[null]";
        }
        switch (n3) {
            case 0: {
                return new Integer(kof2.getGUID().getObjectGUID());
            }
            case 1: {
                if (kof2 instanceof gqn) {
                    return ((gqn)kof2).big();
                }
                if (kof2 instanceof hnl) {
                    return ((hnl)kof2).btD();
                }
                if (kof2.getObjectType() == 28) {
                    return kof2.getClass().getSimpleName() + " (" + kof2.getObjectDescriptionFilename() + ")";
                }
                return kof2.getObjectDescriptionFilename();
            }
            case 2: {
                if (kof2.getObjectType() > kiv.kxa.length) {
                    dkh.c(4, this.getClass().getSimpleName(), "getValueAt() WrongObjectType [" + kof2.getObjectType() + "] for Object [" + kof2 + "]");
                    return "INVALID TYPE = " + kof2.getObjectType();
                }
                return kiv.kxa[kof2.getObjectType()];
            }
            case 3: {
                if (kof2 instanceof bnz) {
                    bnz bnz2 = (bnz)((Object)kof2);
                    SFVector3 sFVector3 = bnz2.getPosition();
                    return hip.ca(sFVector3) + "(" + hip.cb(sFVector3) + ")";
                }
                return "--";
            }
            case 4: {
                String string = (String)act.ahF.get(kof2.getGUID());
                if (string == null) {
                    return "--";
                }
                return string;
            }
        }
        dkh.c(4, this.getClass().getName(), "Default case for Type[" + n3 + "] called. Ops?");
        return null;
    }

    @Override
    public String getColumnName(int n2) {
        return this.akq[n2];
    }

    public int[] GB() {
        return this.bpE;
    }
}

