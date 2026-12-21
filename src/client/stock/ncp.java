// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class ncp
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView bono;

    public ncp(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bono = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bono.bomt.getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        if (this.bono.bomr.isSelected()) {
            String string2 = this.bono.boms.getText();
            if (string2 == null || string2.trim().equals("")) {
                return;
            }
            this.bono.bomn.acu(string2, string);
        } else {
            this.bono.bomn.bqa(string);
        }
    }
}

