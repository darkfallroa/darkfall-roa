// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class oif
extends JTable {
    private nhv ajf = nhv.sgx();
    private ofh bxgf = null;

    public oif() {
    }

    public oif(ofh ofh2) {
        super(ofh2);
        this.bxgf = ofh2;
    }

    public nnb tld() {
        return this.bxgf.ecf(this.getSelectedRow());
    }
}

