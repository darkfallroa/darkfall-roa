// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;

class qu
extends AbstractListModel {
    final /* synthetic */ drj Ly;

    qu(drj drj2) {
        this.Ly = drj2;
    }

    @Override
    public Object getElementAt(int n2) {
        return drj.a(this.Ly).get(n2);
    }

    @Override
    public int getSize() {
        return drj.a(this.Ly).size();
    }
}

