// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class cbp
implements ChangeListener {
    final /* synthetic */ gtx dww;

    cbp(gtx gtx2) {
        this.dww = gtx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        gtx.a(this.dww, new SFColorRGBA(gtx.c(this.dww).getColor()));
        gtx.d(this.dww).setColor(gtx.c(this.dww).getColor());
    }
}

