// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class ppo
implements ChangeListener {
    final /* synthetic */ ppf cayq;

    ppo(ppf ppf2) {
        this.cayq = ppf2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cayq.ada(new SFColorRGBA(this.cayq.cayc.getColor()));
        this.cayq.cayb.aab(this.cayq.cayc.getColor());
    }
}

