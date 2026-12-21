// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pcq
implements ActionListener {
    final /* synthetic */ pcp bzly;

    pcq(pcp pcp2) {
        this.bzly = pcp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzly.abt(actionEvent);
    }
}

