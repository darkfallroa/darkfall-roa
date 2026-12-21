// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ocr
implements ChangeListener {
    final /* synthetic */ int bwsi;
    final /* synthetic */ ocn bwsj;

    ocr(ocn ocn2, int n) {
        this.bwsj = ocn2;
        this.bwsi = n;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bwsj.aac(this.bwsj.bwrv[this.bwsi].cod(), this.bwsi);
    }
}

