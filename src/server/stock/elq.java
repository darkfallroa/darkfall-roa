// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class elq
implements ChangeListener {
    final /* synthetic */ jah frd;
    final /* synthetic */ atz fre;

    elq(atz atz2, jah jah2) {
        this.fre = atz2;
        this.frd = jah2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        float f2 = (float)this.fre.bhv.getValue() / 255.0f;
        atz.a(this.fre, new SFColorRGBA(this.fre.TY.r, this.fre.TY.g, this.fre.TY.b, f2));
    }
}

