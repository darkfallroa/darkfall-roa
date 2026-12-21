// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ogk
implements ActionListener {
    final /* synthetic */ ogb bxcj;

    ogk(ogb ogb2) {
        this.bxcj = ogb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxcj.ace(actionEvent);
    }
}

