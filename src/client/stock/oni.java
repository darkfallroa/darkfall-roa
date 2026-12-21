// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class oni
implements ActionListener {
    final /* synthetic */ onf bxru;

    oni(onf onf2) {
        this.bxru = onf2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxru.adp(actionEvent);
    }
}

