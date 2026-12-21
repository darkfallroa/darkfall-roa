// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class piq
implements ActionListener {
    final /* synthetic */ pio cagu;

    piq(pio pio2) {
        this.cagu = pio2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cagu.aas(actionEvent);
    }
}

