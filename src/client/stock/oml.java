// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oml
implements ActionListener {
    final /* synthetic */ omk bxpn;

    oml(omk omk2) {
        this.bxpn = omk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxpn.ade(actionEvent);
    }
}

