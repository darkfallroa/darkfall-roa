// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class fsr
extends AbstractListModel {
    final /* synthetic */ jah dB;

    fsr(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public Object getElementAt(int n2) {
        return lut.N((Integer)jah.j(this.dB).get(n2)) + "*";
    }

    @Override
    public int getSize() {
        return jah.j(this.dB).size();
    }
}

