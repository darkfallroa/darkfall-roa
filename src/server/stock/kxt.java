// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class kxt
implements ChangeListener {
    final /* synthetic */ kea dEo;

    kxt(kea kea2) {
        this.dEo = kea2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n2 = kea.c(this.dEo).getValue();
        kea.d(this.dEo).setText(String.valueOf(n2));
    }
}

