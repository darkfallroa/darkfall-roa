// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class kue
extends AbstractAction {
    final /* synthetic */ hua lC;

    kue(hua hua2) {
        this.lC = hua2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = hua.g(this.lC).getText();
        String string2 = (String)hua.l(this.lC).getSelectedItem();
    }
}

