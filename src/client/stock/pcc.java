// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pcc
implements ActionListener {
    final /* synthetic */ pbs bzla;

    pcc(pbs pbs2) {
        this.bzla = pbs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzla.acn(actionEvent);
    }
}

