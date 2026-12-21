// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class olj
implements ActionListener {
    final /* synthetic */ olg bxnl;

    olj(olg olg2) {
        this.bxnl = olg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxnl.aar(actionEvent);
    }
}

