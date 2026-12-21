// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFScatterToolWorker;

class okd
implements ChangeListener {
    final /* synthetic */ oka bxla;

    okd(oka oka2) {
        this.bxla = oka2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        SFScatterToolWorker sFScatterToolWorker = this.bxla.bxkw.alj();
        if (sFScatterToolWorker != null) {
            sFScatterToolWorker.setRadius(this.bxla.bxkg.cod());
        }
    }
}

