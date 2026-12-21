// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lhy
implements ActionListener {
    final /* synthetic */ cmh ljI;

    lhy(cmh cmh2) {
        this.ljI = cmh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cmh.c(this.ljI, actionEvent);
    }
}

