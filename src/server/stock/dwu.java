// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dwu
implements ActionListener {
    final /* synthetic */ aiv nd;

    dwu(aiv aiv2) {
        this.nd = aiv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        aiv.a(this.nd, actionEvent);
    }
}

