// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class azf
implements ActionListener {
    final /* synthetic */ xg brq;

    azf(xg xg2) {
        this.brq = xg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.brq.setVisible(false);
    }
}

