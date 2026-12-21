// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class omm
implements ActionListener {
    final /* synthetic */ omk bxpo;

    omm(omk omk2) {
        this.bxpo = omk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxpo.aas(actionEvent);
    }
}

