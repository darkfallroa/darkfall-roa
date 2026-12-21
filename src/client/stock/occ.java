// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class occ
extends JTable {
    private obz bwqw = null;

    public occ() {
    }

    public occ(obz obz2) {
        super(obz2);
        this.bwqw = obz2;
    }

    public String thr() {
        nhv.aav(0, this.getClass().getName(), "Getting selected object!");
        return this.bwqw.ece(this.getSelectedRow());
    }
}

