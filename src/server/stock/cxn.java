// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class cxn
implements ChangeListener {
    final /* synthetic */ int efZ;
    final /* synthetic */ bgb efY;

    cxn(bgb bgb2, int n2) {
        this.efY = bgb2;
        this.efZ = n2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        bgb.b(this.efY, bgb.d(this.efY)[this.efZ].getValue(), this.efZ);
    }
}

