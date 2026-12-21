// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class hk
extends AbstractAction {
    final /* synthetic */ hua lC;

    hk(hua hua2) {
        this.lC = hua2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)hua.h(this.lC).getSelectedItem();
        String string2 = hua.i(this.lC).getText();
        String string3 = (String)hua.j(this.lC).getSelectedItem();
        String string4 = hua.e(this.lC).getText();
        hua.f(this.lC).b(string, string2, string3, string4);
    }
}

