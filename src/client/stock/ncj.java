// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class ncj
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView boni;

    public ncj(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.boni = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.boni.bomv.getText();
        if (string == null || string.trim().equals("")) {
            return;
        }
        this.boni.bomn.bqb(string);
    }
}

