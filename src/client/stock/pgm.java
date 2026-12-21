// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class pgm
extends AbstractAction {
    final /* synthetic */ pfv caao;

    pgm(pfv pfv2, String string) {
        this.caao = pfv2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.caao.bzxx = 1;
        this.caao.bzyd.setEnabled(true);
    }
}

