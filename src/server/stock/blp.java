// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class blp
implements ChangeListener {
    final /* synthetic */ ivn cCZ;

    blp(ivn ivn2) {
        this.cCZ = ivn2;
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        ivn.a(this.cCZ, changeEvent);
    }
}

