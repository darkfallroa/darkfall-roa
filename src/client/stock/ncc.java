// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class ncc
extends AbstractAction {
    final /* synthetic */ nbu bome;

    ncc(nbu nbu2, String string) {
        this.bome = nbu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bome.rya();
    }
}

