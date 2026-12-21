// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oib
implements ActionListener {
    final /* synthetic */ ohy bxgb;

    oib(ohy ohy2) {
        this.bxgb = ohy2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxgb.acm(actionEvent);
    }
}

