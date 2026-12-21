// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class ovi
extends AbstractListModel {
    final /* synthetic */ ovg bywc;

    ovi(ovg ovg2) {
        this.bywc = ovg2;
    }

    @Override
    public Object getElementAt(int n) {
        if (this.bywc.bmqc == null) {
            return "(no tile loaded)";
        }
        if (n < 0 || n >= this.bywc.bmqc.length) {
            return n + 1 + ": (empty - Change Material to add)";
        }
        ows ows2 = (ows)this.bywc.byti.get(this.bywc.bmqc[n]);
        if (ows2 == null) {
            return n + 1 + ": (unknown material id " + this.bywc.bmqc[n] + ")";
        }
        return n + 1 + ":" + ows2.DisplayName;
    }

    @Override
    public int getSize() {
        return 8;
    }
}

