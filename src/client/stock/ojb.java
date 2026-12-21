// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class ojb
extends AbstractAction {
    final /* synthetic */ oip bxhy;

    ojb(oip oip2, String string, Icon icon) {
        this.bxhy = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxhy.bxgv.setScale(2.0 * this.bxhy.bxgv.getScale());
    }
}

