// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pel
implements ActionListener {
    final /* synthetic */ ped bzuj;

    pel(ped ped2) {
        this.bzuj = ped2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzuj.txg();
    }
}

