// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class apz
implements ChangeListener {
    final /* synthetic */ int aOy;
    final /* synthetic */ gdp aOz;

    apz(gdp gdp2, int n2) {
        this.aOz = gdp2;
        this.aOy = n2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        efr efr2 = gdp.b(this.aOz).aup().jt(this.aOy);
        efr2.cL(gdp.c(this.aOz).getValue());
    }
}

