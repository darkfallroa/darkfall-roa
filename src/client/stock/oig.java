// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JTable;

public class oig
extends JTable {
    private ogm bxgg = null;

    public oig() {
    }

    public oig(ogm ogm2) {
        super(ogm2);
        this.bxgg = ogm2;
    }

    public nnh tle() {
        nhv.aav(0, this.getClass().getName(), "Getting selected object!");
        return this.bxgg.eck(this.getSelectedRow());
    }

    public ogm tlf() {
        return (ogm)this.getModel();
    }
}

