// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ddo
implements ActionListener {
    final /* synthetic */ ghw eoI;

    ddo(ghw ghw2) {
        this.eoI = ghw2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        ghw.a(this.eoI, actionEvent);
    }
}

