// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class pop
implements ChangeListener {
    final /* synthetic */ pon cawu;

    pop(pon pon2) {
        this.cawu = pon2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.cawu.acz(new SFColorRGBA(this.cawu.cawr.getColor()));
        this.cawu.cawq.aab(this.cawu.cawr.getColor());
    }
}

