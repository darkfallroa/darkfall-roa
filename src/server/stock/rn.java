// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import spenefett.util.SFColorRGBA;

class rn
implements ChangeListener {
    final /* synthetic */ cdi Md;

    rn(cdi cdi2) {
        this.Md = cdi2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        cdi.a(this.Md, new SFColorRGBA(cdi.a(this.Md).getColor()));
        cdi.b(this.Md).setColor(cdi.a(this.Md).getColor());
    }
}

