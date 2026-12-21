// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class pao
extends AbstractListModel {
    final /* synthetic */ ozk bzhq;

    pao(ozk ozk2) {
        this.bzhq = ozk2;
    }

    @Override
    public Object getElementAt(int n) {
        return this.bzhq.bzfw.get(n);
    }

    @Override
    public int getSize() {
        return this.bzhq.bzfw.size();
    }
}

