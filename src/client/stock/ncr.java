// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class ncr
extends AbstractAction {
    final /* synthetic */ SFXMLVerifierPropertyView bonq;

    public ncr(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonq = sFXMLVerifierPropertyView;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = this.bonq.bnxs.ruw();
        this.bonq.bomv.setText(string);
    }
}

