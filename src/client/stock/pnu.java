// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pnu
implements ChangeListener {
    final /* synthetic */ pnq cauf;

    pnu(pnq pnq2) {
        this.cauf = pnq2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cauf.acs(new SFColorRGBA(this.cauf.catz.getColor()));
        this.cauf.caua.aab(this.cauf.catz.getColor());
    }
}

