// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pej
implements ActionListener {
    final /* synthetic */ ped bzuh;

    pej(ped ped2) {
        this.bzuh = ped2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzuh.txm();
    }
}

