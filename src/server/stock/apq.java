// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class apq
implements ActionListener {
    final /* synthetic */ kfs aNL;

    apq(kfs kfs2) {
        this.aNL = kfs2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        kfs.a(this.aNL, actionEvent);
    }
}

