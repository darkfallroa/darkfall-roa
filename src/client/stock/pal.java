// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pal
implements ActionListener {
    final /* synthetic */ ozk bzhn;

    pal(ozk ozk2) {
        this.bzhn = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhn.aeo(actionEvent.getSource());
    }
}

