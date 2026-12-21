// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gad
implements ActionListener {
    final /* synthetic */ irk hbE;

    gad(irk irk2) {
        this.hbE = irk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        irk.a(this.hbE, actionEvent);
    }
}

