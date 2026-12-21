// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class ojc
extends AbstractAction {
    final /* synthetic */ oip bxhz;

    ojc(oip oip2, String string, Icon icon) {
        this.bxhz = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxhz.bxgv.setScale(this.bxhz.bxgv.getScale() / 2.0);
    }
}

