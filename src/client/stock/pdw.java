// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class pdw
implements ChangeListener {
    final /* synthetic */ int bzqh;
    final /* synthetic */ pdt bzqi;

    pdw(pdt pdt2, int n) {
        this.bzqi = pdt2;
        this.bzqh = n;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        afu afu2 = this.bzqi.ajmn.gvx().adb(this.bzqh);
        afu2.aak(this.bzqi.bzpy.cod());
    }
}

