// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class fxu
implements ActionListener {
    final /* synthetic */ blc gYR;

    fxu(blc blc2) {
        this.gYR = blc2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        blc.b(this.gYR, actionEvent);
    }
}

