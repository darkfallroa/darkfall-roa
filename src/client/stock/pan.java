// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class pan
implements ActionListener {
    final /* synthetic */ ozk bzhp;

    pan(ozk ozk2) {
        this.bzhp = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bzhp.aeq(actionEvent.getSource());
    }
}

