// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oic
implements ActionListener {
    final /* synthetic */ ohy bxgc;

    oic(ohy ohy2) {
        this.bxgc = ohy2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxgc.acn(actionEvent);
    }
}

