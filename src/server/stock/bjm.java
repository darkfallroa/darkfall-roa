// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class bjm
implements ChangeListener {
    final /* synthetic */ emu cvQ;

    bjm(emu emu2) {
        this.cvQ = emu2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        emu.a(this.cvQ, new SFColorRGBA(emu.a(this.cvQ).getColor()));
        emu.b(this.cvQ).setColor(emu.a(this.cvQ).getColor());
    }
}

