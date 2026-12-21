// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class apo
implements ActionListener {
    final /* synthetic */ kfs aNL;

    apo(kfs kfs2) {
        this.aNL = kfs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        kfs.b(this.aNL, actionEvent);
    }
}

