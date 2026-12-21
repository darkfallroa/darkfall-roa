// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class ety
extends AbstractAction {
    final /* synthetic */ hjq coB;

    ety(hjq hjq2, String string) {
        this.coB = hjq2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.coB.imw = this.coB.Mb();
        this.coB.dSS.setModel(this.coB.imw);
    }
}

