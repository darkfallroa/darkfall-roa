// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class oja
extends AbstractAction {
    final /* synthetic */ oip bxhx;

    oja(oip oip2, String string, Icon icon) {
        this.bxhx = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxhx.bxgv.setScale(1.0);
    }
}

