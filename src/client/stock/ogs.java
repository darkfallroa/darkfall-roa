// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogs
implements ChangeListener {
    final /* synthetic */ ogr bxdd;

    ogs(ogr ogr2) {
        this.bxdd = ogr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxdd.bab(this.bxdd.bxcv.cod());
    }
}

