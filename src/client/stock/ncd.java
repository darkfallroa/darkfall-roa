// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class ncd
extends AbstractAction {
    final /* synthetic */ nbu bomf;

    ncd(nbu nbu2, String string) {
        this.bomf = nbu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bomf.ruo();
    }
}

