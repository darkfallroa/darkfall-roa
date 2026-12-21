// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lhx
implements ActionListener {
    final /* synthetic */ cmh ljI;

    lhx(cmh cmh2) {
        this.ljI = cmh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cmh.d(this.ljI, actionEvent);
    }
}

