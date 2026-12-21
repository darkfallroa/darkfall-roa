// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ohb
implements ChangeListener {
    final /* synthetic */ ogx bxdr;

    ohb(ogx ogx2) {
        this.bxdr = ogx2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdr.afri.bqa(this.bxdr.bxcz.tfp());
        if (this.bxdr.bxcz.tfp()) {
            this.bxdr.bxda.bqs(false);
        }
        this.bxdr.bxdb.setEnabled(this.bxdr.bxcz.tfp());
    }
}

