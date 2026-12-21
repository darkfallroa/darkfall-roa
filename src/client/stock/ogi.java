// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ogi
implements ActionListener {
    final /* synthetic */ ogb bxch;

    ogi(ogb ogb2) {
        this.bxch = ogb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxch.acd(actionEvent);
    }
}

