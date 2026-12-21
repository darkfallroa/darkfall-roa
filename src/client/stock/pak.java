// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pak
implements ActionListener {
    final /* synthetic */ ozk bzhm;

    pak(ozk ozk2) {
        this.bzhm = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhm.aep(actionEvent.getSource());
    }
}

