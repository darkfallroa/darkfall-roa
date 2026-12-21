// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

class myq
extends AbstractAction {
    final /* synthetic */ myo bocr;

    myq(myo myo2) {
        this.bocr = myo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        int n;
        String string;
        String string2 = (String)this.bocr.bock.getSelectedItem();
        int n2 = SFAttributeTypes.ace(string2);
        if (n2 <= 0) {
            nhv.aav(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() AttributeName '" + string2 + "' is invalid.");
            return;
        }
        if (SFAttributeTypes.aec(n2)) {
            string = (String)this.bocr.bocl.getSelectedItem();
            n = 0;
            if (string.equals("Plain")) {
                n = 0;
            } else if (string.equals("Min")) {
                n = 1;
            } else if (string.equals("Max")) {
                n = 2;
            } else if (string.equals("MaxMax")) {
                n = 4;
            } else {
                nhv.aav(5, "SFXMLGamelogicConfigPropertyView", "createAttributePane() AttributeRelationName '" + string + "' is invalid.");
                return;
            }
            n2 = SFAttributeTypes.aan(n2, n);
        }
        if ((string = this.bocr.boco.getText()) == null || string.trim().equals("")) {
            nhv.aav(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() AttributeValue '" + string + "' is invalid.");
            return;
        }
        n = this.bocr.bocj.isSelected();
    }
}

