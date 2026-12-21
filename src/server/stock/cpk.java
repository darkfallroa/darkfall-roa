// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cpk
implements ChangeListener {
    final /* synthetic */ hbz dSn;

    cpk(hbz hbz2) {
        this.dSn = hbz2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int n2 = hbz.k(this.dSn).getValue();
        float f2 = (float)n2 / 10.0f;
        hbz.l(this.dSn).setText(String.valueOf(f2));
    }
}

