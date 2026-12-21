// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pir
implements ActionListener {
    final /* synthetic */ pio cagv;

    pir(pio pio2) {
        this.cagv = pio2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cagv.aar(actionEvent);
    }
}

