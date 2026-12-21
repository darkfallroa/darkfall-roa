// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nzf
implements ActionListener {
    final /* synthetic */ nzd bwid;

    nzf(nzd nzd2) {
        this.bwid = nzd2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwid.aak(actionEvent);
    }
}

