// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class plx
extends AbstractAction {
    final /* synthetic */ plv capi;

    plx(plv plv2, String string) {
        this.capi = plv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.capi.aab(this.capi.capa, true);
    }
}

