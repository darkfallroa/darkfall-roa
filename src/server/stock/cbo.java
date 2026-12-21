// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class cbo
implements ChangeListener {
    final /* synthetic */ gtx dww;

    cbo(gtx gtx2) {
        this.dww = gtx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        gtx.b(this.dww, new SFColorRGBA(gtx.e(this.dww).getColor()));
        gtx.f(this.dww).setColor(gtx.e(this.dww).getColor());
    }
}

