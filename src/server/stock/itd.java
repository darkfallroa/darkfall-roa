// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class itd
extends AbstractAction {
    final /* synthetic */ btp jfP;

    itd(btp btp2, String string) {
        this.jfP = btp2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.jfP.Wu.aXB();
    }
}

