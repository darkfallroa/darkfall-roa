// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class ouq
extends AbstractListModel {
    final /* synthetic */ ouh bytt;

    ouq(ouh ouh2) {
        this.bytt = ouh2;
    }

    @Override
    public Object getElementAt(int n) {
        if (this.bytt.bmqc == null || n < 0 || n >= this.bytt.bmqc.length) {
            return "Material not loaded yet";
        }
        owt owt2 = (owt)this.bytt.byti.get(this.bytt.bmqc[n]);
        if (owt2 == null) {
            return "no glob mat at " + n;
        }
        return n + 1 + ":" + owt2.DisplayName;
    }

    @Override
    public int getSize() {
        return 8;
    }
}

