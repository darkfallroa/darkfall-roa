// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class kxw
implements ChangeListener {
    final /* synthetic */ kea dEo;

    kxw(kea kea2) {
        this.dEo = kea2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        kea.a(this.dEo, kea.e(this.dEo).getColor());
    }
}

