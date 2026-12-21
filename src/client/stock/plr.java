// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class plr
implements ActionListener {
    final /* synthetic */ plq caot;

    plr(plq plq2) {
        this.caot = plq2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caot.agn(actionEvent);
    }
}

