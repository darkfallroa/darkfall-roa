// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class nbx
extends AbstractAction {
    final /* synthetic */ nbu bolz;

    nbx(nbu nbu2, String string) {
        this.bolz = nbu2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.bolz.boli = this.bolz.rul();
        this.bolz.bolh.setModel(this.bolz.boli);
    }
}

