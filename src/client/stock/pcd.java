// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pcd
implements ActionListener {
    final /* synthetic */ pbs bzlb;

    pcd(pbs pbs2) {
        this.bzlb = pbs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzlb.afo(actionEvent);
    }
}

