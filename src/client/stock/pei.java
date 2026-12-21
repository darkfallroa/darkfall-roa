// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pei
implements ActionListener {
    final /* synthetic */ ped bzug;

    pei(ped ped2) {
        this.bzug = ped2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ped ped2 = this.bzug;
        ped2.bzqt.toc();
    }
}

