// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class efs
implements ActionListener {
    final /* synthetic */ bkt fiJ;

    efs(bkt bkt2) {
        this.fiJ = bkt2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        bkt.c(this.fiJ, actionEvent);
    }
}

