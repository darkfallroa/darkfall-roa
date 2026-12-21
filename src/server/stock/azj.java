// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class azj
implements ActionListener {
    final /* synthetic */ xg brq;

    azj(xg xg2) {
        this.brq = xg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        xg.a(this.brq).removeAll();
        if (xg.b(this.brq)) {
            xg.a(this.brq, xg.c(this.brq).getText());
        } else {
            xg.b(this.brq, xg.c(this.brq).getText());
        }
    }
}

