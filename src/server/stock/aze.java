// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class aze
implements ActionListener {
    final /* synthetic */ xg brq;

    aze(xg xg2) {
        this.brq = xg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (xg.h(this.brq).isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < xg.h(this.brq).size(); ++i2) {
            ((inz)xg.h(this.brq).get(i2)).mm(false);
        }
    }
}

