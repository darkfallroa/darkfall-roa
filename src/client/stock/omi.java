// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class omi
implements ActionListener {
    final /* synthetic */ omf bxpf;

    omi(omf omf2) {
        this.bxpf = omf2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxpf.aar(actionEvent);
    }
}

