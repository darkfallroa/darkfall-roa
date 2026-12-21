// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class lux
extends AbstractAction {
    final /* synthetic */ ijg lzb;

    lux(ijg ijg2) {
        this.lzb = ijg2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n2;
        String string;
        String string2 = (String)ijg.b(this.lzb).getSelectedItem();
        int n3 = nc.ai(string2);
        if (n3 <= 0) {
            dkh.c(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() AttributeName '" + string2 + "' is invalid.");
            return;
        }
        if (nc.bl(n3)) {
            string = (String)ijg.a(this.lzb).getSelectedItem();
            n2 = 0;
            if (string.equals("Plain")) {
                n2 = 0;
            } else if (string.equals("Min")) {
                n2 = 1;
            } else if (string.equals("Max")) {
                n2 = 2;
            } else if (string.equals("MaxMax")) {
                n2 = 4;
            } else {
                dkh.c(5, "SFXMLGamelogicConfigPropertyView", "createAttributePane() AttributeRelationName '" + string + "' is invalid.");
                return;
            }
            n3 = nc.k(n3, n2);
        }
        if ((string = ijg.c(this.lzb).getText()) == null || string.trim().equals("")) {
            dkh.c(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() AttributeValue '" + string + "' is invalid.");
            return;
        }
        n2 = ijg.d(this.lzb).isSelected();
    }
}

