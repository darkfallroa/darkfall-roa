// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class bps
extends JTable {
    dkh Ua = dkh.aqz();
    private gha cKH = null;

    public bps() {
    }

    public bps(gha gha2) {
        super(gha2);
        this.cKH = gha2;
        this.setTransferHandler(new kgh("[!ObjectSpace!]"));
        this.setDragEnabled(true);
    }

    public guv UO() {
        guv guv2 = this.cKH.wd(this.getSelectedRow());
        dkh.c(0, this.getClass().getName(), "Getting ObjectSpace [" + guv2.getGUID() + "]");
        return guv2;
    }

    public Object UP() {
        System.out.println("SFJTable: Getting selected object!");
        int n2 = this.getSelectedRow();
        String string = (String)this.getValueAt(n2, 0);
        System.out.println("SFJTable: Getting selected object! DONE");
        return string;
    }
}

