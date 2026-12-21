// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class abo
extends JTable {
    private lsi ads = null;

    public abo() {
    }

    public abo(lsi lsi2) {
        super(lsi2);
        this.ads = lsi2;
    }

    public String rS() {
        dkh.c(0, this.getClass().getName(), "Getting selected object!");
        return this.ads.Ly(this.getSelectedRow());
    }
}

