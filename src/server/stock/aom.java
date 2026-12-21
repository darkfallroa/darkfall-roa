// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class aom
implements ActionListener {
    final /* synthetic */ gtb aMd;

    aom(gtb gtb2) {
        this.aMd = gtb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        gtb.c(this.aMd, actionEvent);
    }
}

