// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;

public class ncm
implements ItemListener {
    final /* synthetic */ SFXMLVerifierPropertyView bonl;

    public ncm(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonl = sFXMLVerifierPropertyView;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        if (this.bonl.bomr.isSelected()) {
            this.bonl.boms.setEnabled(true);
            this.bonl.boms.setEditable(true);
        } else {
            this.bonl.boms.setEnabled(false);
            this.bonl.boms.setEditable(false);
        }
    }
}

