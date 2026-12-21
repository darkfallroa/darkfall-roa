// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class aqa
implements ChangeListener {
    final /* synthetic */ bka aOA;
    final /* synthetic */ gdp aOz;

    aqa(gdp gdp2, bka bka2) {
        this.aOz = gdp2;
        this.aOA = bka2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        this.aOA.cL(gdp.a(this.aOz).getValue());
    }
}

