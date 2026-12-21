// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ohq
implements ActionListener {
    final /* synthetic */ ohp bxfa;

    ohq(ohp ohp2) {
        this.bxfa = ohp2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxfa.aci(actionEvent);
    }
}

