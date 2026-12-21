// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ong
implements ActionListener {
    final /* synthetic */ onf bxrs;

    ong(onf onf2) {
        this.bxrs = onf2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxrs.adq(actionEvent);
    }
}

