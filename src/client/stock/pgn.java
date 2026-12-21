// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class pgn
extends AbstractAction {
    final /* synthetic */ pfv caap;

    pgn(pfv pfv2, String string) {
        this.caap = pfv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caap.bzxx = 2;
        this.caap.bzyd.setEnabled(true);
    }
}

