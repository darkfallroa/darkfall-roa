// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class dro
extends AbstractAction {
    final /* synthetic */ fpd eBJ;

    dro(fpd fpd2, String string) {
        this.eBJ = fpd2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.eBJ.Wu.n(fpd.c(this.eBJ));
    }
}

