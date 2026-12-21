// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogv
implements ChangeListener {
    final /* synthetic */ ogr bxdg;

    ogv(ogr ogr2) {
        this.bxdg = ogr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdg.bxcu.bqa(this.bxdg.bxcz.tfp());
        if (this.bxdg.bxcz.tfp()) {
            this.bxdg.bxda.bqs(false);
        }
        this.bxdg.bxdb.setEnabled(this.bxdg.bxcz.tfp());
    }
}

