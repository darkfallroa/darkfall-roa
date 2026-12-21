// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class ia
implements ChangeListener {
    final /* synthetic */ aiv nd;

    ia(aiv aiv2) {
        this.nd = aiv2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        aiv.w(this.nd).setColor(aiv.v(this.nd).getColor());
        aiv.b(this.nd, new SFColorRGBA(aiv.v(this.nd).getColor()));
    }
}

