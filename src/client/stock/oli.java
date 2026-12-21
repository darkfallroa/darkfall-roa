// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oli
implements ActionListener {
    final /* synthetic */ olg bxnk;

    oli(olg olg2) {
        this.bxnk = olg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxnk.aas(actionEvent);
    }
}

