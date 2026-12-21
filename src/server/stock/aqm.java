// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class aqm
implements ChangeListener {
    final /* synthetic */ int aPb;
    final /* synthetic */ gdp aOz;

    aqm(gdp gdp2, int n2) {
        this.aOz = gdp2;
        this.aPb = n2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        efr efr2 = gdp.b(this.aOz).aup().jt(this.aPb);
        efr2.cL(gdp.d(this.aOz).getValue());
    }
}

