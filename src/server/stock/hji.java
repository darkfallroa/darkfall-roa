// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class hji
extends JTable {
    private dkh Ua = dkh.aqz();
    private hsi ime = null;

    public hji() {
    }

    public hji(hsi hsi2) {
        super(hsi2);
        this.ime = hsi2;
    }

    public bfq bqZ() {
        return this.ime.dk(this.getSelectedRow());
    }
}

