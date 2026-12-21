// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pbz
implements ActionListener {
    final /* synthetic */ pbs bzkx;

    pbz(pbs pbs2) {
        this.bzkx = pbs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzkx.afs(actionEvent);
    }
}

