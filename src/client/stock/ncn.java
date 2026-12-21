// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class ncn
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView bonm;

    public ncn(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonm = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bonm.bnxs.ruv();
        this.bonm.bomt.setText(string);
    }
}

