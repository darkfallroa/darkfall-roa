// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;

class hft
implements MenuListener {
    final /* synthetic */ emz ddF;

    hft(emz emz2) {
        this.ddF = emz2;
    }

    @Override
    public void menuCanceled(MenuEvent menuEvent) {
    }

    @Override
    public void menuDeselected(MenuEvent menuEvent) {
        this.ddF.removeAll();
    }

    @Override
    public void menuSelected(MenuEvent menuEvent) {
        emz.b(this.ddF);
    }
}

