// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ogt
implements ChangeListener {
    final /* synthetic */ ogr bxde;

    ogt(ogr ogr2) {
        this.bxde = ogr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bxde.baa(this.bxde.bxcw.cod());
    }
}

