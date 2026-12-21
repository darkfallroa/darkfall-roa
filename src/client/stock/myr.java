// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;

class myr
extends AbstractAction {
    final /* synthetic */ myo bocs;

    myr(myo myo2) {
        this.bocs = myo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)this.bocs.bocm.getSelectedItem();
        int n = this.bocs.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() SkillName '" + string + "' is invalid.");
            return;
        }
        String string2 = (String)this.bocs.bocn.getSelectedItem();
        String string3 = this.bocs.bocp.getText();
        if (string3 == null || string3.trim().equals("")) {
            nhv.aav(5, "SFXMLGamelogicConfigPropertyView.SendMessageButton", "actionPerformed() PropertyValue '" + string3 + "' is invalid.");
            return;
        }
    }
}

