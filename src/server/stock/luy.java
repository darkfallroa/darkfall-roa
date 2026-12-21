// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class luy
extends AbstractAction {
    final /* synthetic */ ijg lzb;

    luy(ijg ijg2) {
        this.lzb = ijg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)ijg.e(this.lzb).getSelectedItem();
        int n2 = ijg.f(this.lzb).getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() SkillName '" + string + "' is invalid.");
            return;
        }
        String string2 = (String)ijg.g(this.lzb).getSelectedItem();
        String string3 = ijg.h(this.lzb).getText();
        if (string3 == null || string3.trim().equals("")) {
            dkh.c(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() PropertyValue '" + string3 + "' is invalid.");
            return;
        }
    }
}

