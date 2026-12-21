// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class iph
extends AbstractAction {
    final /* synthetic */ bgy jbi;

    iph(bgy bgy2, String string) {
        this.jbi = bgy2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.jbi.Wu.aXy();
    }
}

