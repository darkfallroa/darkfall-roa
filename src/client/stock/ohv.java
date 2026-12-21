// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ohv
implements ActionListener {
    final /* synthetic */ oht bxfm;

    ohv(oht oht2) {
        this.bxfm = oht2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxfm.ack(actionEvent);
    }
}

