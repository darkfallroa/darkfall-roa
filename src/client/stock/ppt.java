// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class ppt
implements ChangeListener {
    final /* synthetic */ ppq cazq;

    ppt(ppq ppq2) {
        this.cazq = ppq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cazq.adc(new SFColorRGBA(this.cazq.cazk.getColor()));
        this.cazq.cayu.aab(this.cazq.cazk.getColor());
    }
}

