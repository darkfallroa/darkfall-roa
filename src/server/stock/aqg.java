// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class aqg
implements ActionListener {
    final /* synthetic */ exf aOI;
    final /* synthetic */ gdp aOz;

    aqg(gdp gdp2, exf exf2) {
        this.aOz = gdp2;
        this.aOI = exf2;
    }

    @Override
    public final void actionPerformed(ActionEvent actionEvent) {
        this.aOI.hL(gdp.g(this.aOz).awL());
    }
}

