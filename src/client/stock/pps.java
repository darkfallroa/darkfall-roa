// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pps
implements ChangeListener {
    final /* synthetic */ ppq cazp;

    pps(ppq ppq2) {
        this.cazp = ppq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cazp.adb(new SFColorRGBA(this.cazp.cazj.getColor()));
        this.cazp.cayt.aab(this.cazp.cazj.getColor());
    }
}

