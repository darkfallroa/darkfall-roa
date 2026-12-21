// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lhv
implements ActionListener {
    final /* synthetic */ cmh ljI;

    lhv(cmh cmh2) {
        this.ljI = cmh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cmh.e(this.ljI, actionEvent);
    }
}

