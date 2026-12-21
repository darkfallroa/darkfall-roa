// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogw
implements ChangeListener {
    final /* synthetic */ ogr bxdh;

    ogw(ogr ogr2) {
        this.bxdh = ogr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdh.bxcu.bpz(this.bxdh.bxda.tfp());
        if (this.bxdh.bxda.tfp()) {
            this.bxdh.bxcz.bqs(false);
        }
        this.bxdh.bxdc.setEnabled(this.bxdh.bxda.tfp());
    }
}

