// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class pme
extends AbstractAction {
    final /* synthetic */ plv capp;

    pme(plv plv2, String string) {
        this.capp = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.capp.rsj();
    }
}

