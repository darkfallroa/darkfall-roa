// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

class aqj
extends KeyAdapter {
    final /* synthetic */ eme aOK;
    final /* synthetic */ gdp aOz;

    aqj(gdp gdp2, eme eme2) {
        this.aOz = gdp2;
        this.aOK = eme2;
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 10) {
            this.aOK.ib(gdp.f(this.aOz).ait());
        }
    }
}

