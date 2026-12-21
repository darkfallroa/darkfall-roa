// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class por
implements ChangeListener {
    final /* synthetic */ pon caww;

    por(pon pon2) {
        this.caww = pon2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.caww.acv(new SFColorRGBA(this.caww.cawf.getColor()));
        this.caww.cawe.aab(this.caww.cawf.getColor());
    }
}

