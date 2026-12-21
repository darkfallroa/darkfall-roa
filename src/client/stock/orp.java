// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class orp
implements ActionListener {
    final /* synthetic */ orl bynm;

    orp(orl orl2) {
        this.bynm = orl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bynm.aeb(actionEvent);
    }
}

