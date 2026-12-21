// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class fvd
extends AbstractListModel {
    final /* synthetic */ jah dB;

    fvd(jah jah2) {
        this.dB = jah2;
    }

    @Override
    public Object getElementAt(int n2) {
        return jah.v(this.dB).get(n2);
    }

    @Override
    public int getSize() {
        return jah.v(this.dB).size();
    }
}

