// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ocq
implements ChangeListener {
    final /* synthetic */ int bwsg;
    final /* synthetic */ ocn bwsh;

    ocq(ocn ocn2, int n) {
        this.bwsh = ocn2;
        this.bwsg = n;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bwsh.aad(this.bwsh.bwru[this.bwsg].cod(), this.bwsg);
    }
}

