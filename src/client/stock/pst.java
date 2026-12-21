// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pst
implements ActionListener {
    final /* synthetic */ psb cbls;

    pst(psb psb2) {
        this.cbls = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbls.aho(actionEvent);
    }
}

