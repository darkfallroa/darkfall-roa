// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class oeh
implements ChangeListener {
    final /* synthetic */ oec bwxg;

    oeh(oec oec2) {
        this.bwxg = oec2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.bwxg.azz(this.bwxg.bwxa.cod());
    }
}

