// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class jof
extends JTable {
    private cfr jMP = null;

    public jof() {
    }

    public jof(cfr cfr2) {
        super(cfr2);
        this.jMP = cfr2;
    }

    public hb bTb() {
        dkh.c(0, this.getClass().getName(), "Getting selected object!");
        return this.jMP.ln(this.getSelectedRow());
    }

    public cfr bTc() {
        return (cfr)this.getModel();
    }
}

