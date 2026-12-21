// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class peg
implements ActionListener {
    final /* synthetic */ ped bzue;

    peg(ped ped2) {
        this.bzue = ped2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        switch (this.bzue.bzrv.getSelectedIndex()) {
            case 0: {
                this.bzue.edi(0);
                break;
            }
            case 1: {
                this.bzue.edi(1);
                break;
            }
            case 2: {
                this.bzue.edi(2);
            }
        }
    }
}

