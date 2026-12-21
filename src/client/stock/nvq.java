// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

class nvq
implements MenuListener {
    final /* synthetic */ nvl bvzx;

    nvq(nvl nvl2) {
        this.bvzx = nvl2;
    }

    @Override
    public void menuCanceled(MenuEvent menuEvent) {
    }

    @Override
    public void menuDeselected(MenuEvent menuEvent) {
        this.bvzx.removeAll();
    }

    @Override
    public void menuSelected(MenuEvent menuEvent) {
        this.bvzx.syt();
    }
}

