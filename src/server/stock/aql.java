// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class aql
implements ChangeListener {
    final /* synthetic */ int aPa;
    final /* synthetic */ gdp aOz;

    aql(gdp gdp2, int n2) {
        this.aOz = gdp2;
        this.aPa = n2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        efr efr2 = gdp.b(this.aOz).aup().jt(this.aPa);
        efr2.cL(gdp.e(this.aOz).getValue());
    }
}

