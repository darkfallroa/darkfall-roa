// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class aqb
implements ChangeListener {
    final /* synthetic */ efr aOB;
    final /* synthetic */ gdp aOz;

    aqb(gdp gdp2, efr efr2) {
        this.aOz = gdp2;
        this.aOB = efr2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.aOB.cL(gdp.a(this.aOz).getValue());
    }
}

