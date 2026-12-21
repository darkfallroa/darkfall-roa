// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogu
implements ChangeListener {
    final /* synthetic */ ogr bxdf;

    ogu(ogr ogr2) {
        this.bxdf = ogr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdf.bac(this.bxdf.bxcx.cod());
    }
}

