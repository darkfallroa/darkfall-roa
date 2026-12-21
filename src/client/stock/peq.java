// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class peq
implements ActionListener {
    final /* synthetic */ ped bzuo;

    peq(ped ped2) {
        this.bzuo = ped2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzuo.getDesktopPane().add(this.bzuo.bztv);
        this.bzuo.bztv.setVisible(true);
    }
}

