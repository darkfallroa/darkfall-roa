// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class azh
implements ActionListener {
    final /* synthetic */ xg brq;

    azh(xg xg2) {
        this.brq = xg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (xg.b(this.brq)) {
            xg.e(this.brq);
        } else {
            xg.f(this.brq);
        }
    }
}

