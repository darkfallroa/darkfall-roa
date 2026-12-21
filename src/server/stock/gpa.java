// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class gpa
extends AbstractAction {
    final /* synthetic */ aia dTr;

    gpa(aia aia2, String string, Icon icon) {
        this.dTr = aia2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        aia.a(this.dTr).setScale(1.0);
    }
}

