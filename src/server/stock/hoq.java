// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class hoq
implements ChangeListener {
    final /* synthetic */ aoq ii;

    hoq(aoq aoq2) {
        this.ii = aoq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        epl epl2 = aoq.a(this.ii).Qb();
        if (epl2 != null) {
            epl2.setRadius(aoq.b(this.ii).getValue());
        }
    }
}

