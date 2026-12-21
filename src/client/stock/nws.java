// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class nws
implements ActionListener {
    final /* synthetic */ nwr bwdc;

    nws(nwr nwr2) {
        this.bwdc = nwr2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bwdc.aaj(actionEvent);
    }
}

