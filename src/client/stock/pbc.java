// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pbc
implements ChangeListener {
    final /* synthetic */ ozk bziq;
    final /* synthetic */ pba bzir;

    pbc(pba pba2, ozk ozk2) {
        this.bzir = pba2;
        this.bziq = ozk2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        float f = (float)this.bzir.bzik.getValue() / 255.0f;
        this.bzir.aah(new SFColorRGBA(this.bzir.glo.r, this.bzir.glo.g, this.bzir.glo.b, f));
    }
}

