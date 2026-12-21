// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.Icon;

class oiv
extends AbstractAction {
    final /* synthetic */ oip bxhs;

    oiv(oip oip2, String string, Icon icon) {
        this.bxhs = oip2;
        super(string, icon);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bxhs.tlh();
        this.bxhs.age(this.bxhs.bxhl);
    }
}

