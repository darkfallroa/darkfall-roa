// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class ooz
extends JTable {
    nhv ajf = nhv.sgx();
    private pvp bxxf = null;

    public ooz() {
    }

    public ooz(pvp pvp2) {
        super(pvp2);
        this.bxxf = pvp2;
        this.setTransferHandler(new pwn("[!ObjectSpace!]"));
        this.setDragEnabled(true);
    }

    public dxg tpb() {
        dxg dxg2 = this.bxxf.edz(this.getSelectedRow());
        nhv.aav(0, this.getClass().getName(), "Getting ObjectSpace [" + String.valueOf(dxg2.getGUID()) + "]");
        return dxg2;
    }

    public Object tpc() {
        System.out.println("SFJTable: Getting selected object!");
        int n = this.getSelectedRow();
        String string = (String)this.getValueAt(n, 0);
        System.out.println("SFJTable: Getting selected object! DONE");
        return string;
    }
}

