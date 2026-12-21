// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pee
implements ActionListener {
    final /* synthetic */ ped bzuc;

    pee(ped ped2) {
        this.bzuc = ped2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzuc.txf();
    }
}

