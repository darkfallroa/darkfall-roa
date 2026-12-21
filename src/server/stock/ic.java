// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class ic
implements ChangeListener {
    final /* synthetic */ aiv nd;

    ic(aiv aiv2) {
        this.nd = aiv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        aiv.a(this.nd, new SFColorRGBA(aiv.t(this.nd).getColor()));
        aiv.u(this.nd).setColor(aiv.t(this.nd).getColor());
    }
}

