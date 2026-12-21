// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class poe
implements ChangeListener {
    final /* synthetic */ poc cavn;

    poe(poc poc2) {
        this.cavn = poc2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cavn.acu(new SFColorRGBA(this.cavn.cavh.getColor()));
        this.cavn.cavg.aab(this.cavn.cavh.getColor());
    }
}

