// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class dwt
implements ChangeListener {
    final /* synthetic */ aiv nd;

    dwt(aiv aiv2) {
        this.nd = aiv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        aiv.a(this.nd, (float)aiv.a(this.nd).getValue());
    }
}

