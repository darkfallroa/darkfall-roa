// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class juk
implements ChangeListener {
    final /* synthetic */ lke jRe;

    juk(lke lke2) {
        this.jRe = lke2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        float f2 = (float)((double)lke.a(this.jRe).getValue() / (double)lke.b(this.jRe));
        lke.c(this.jRe).setText(Float.toString(f2));
    }
}

