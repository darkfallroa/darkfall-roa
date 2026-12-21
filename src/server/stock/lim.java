// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class lim
implements ActionListener {
    final /* synthetic */ cmh ljI;

    lim(cmh cmh2) {
        this.ljI = cmh2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        cmh.f(this.ljI, actionEvent);
    }
}

