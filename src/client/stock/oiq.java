// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Point;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class oiq
extends AbstractAction {
    final /* synthetic */ oip bxhn;

    oiq(oip oip2, String string, Icon icon) {
        this.bxhn = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxhn.bxgv.aaf(new Point(10, 10));
    }
}

