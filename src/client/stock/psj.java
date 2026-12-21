// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class psj
implements ActionListener {
    final /* synthetic */ psb cbli;

    psj(psb psb2) {
        this.cbli = psb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.cbli.ahk(actionEvent);
    }
}

