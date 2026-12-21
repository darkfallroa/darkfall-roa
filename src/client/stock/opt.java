// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class opt
implements ActionListener {
    final /* synthetic */ ops byfw;

    opt(ops ops2) {
        this.byfw = ops2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byfw.adw(actionEvent);
    }
}

