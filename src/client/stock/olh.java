// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class olh
implements ActionListener {
    final /* synthetic */ olg bxnj;

    olh(olg olg2) {
        this.bxnj = olg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxnj.acy(actionEvent);
    }
}

