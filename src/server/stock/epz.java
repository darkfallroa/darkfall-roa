// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class epz
extends AbstractListModel {
    final /* synthetic */ fup JZ;

    epz(fup fup2) {
        this.JZ = fup2;
    }

    @Override
    public Object getElementAt(int n2) {
        if (fup.g(this.JZ) == null || n2 < 0 || n2 >= fup.g(this.JZ).length) {
            return "Material not loaded yet";
        }
        aoz aoz2 = (aoz)fup.h(this.JZ).get(fup.g(this.JZ)[n2]);
        if (aoz2 == null) {
            return "no glob mat at " + n2;
        }
        return n2 + 1 + ":" + aoz2.DisplayName;
    }

    @Override
    public int getSize() {
        return 8;
    }
}

