// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;

class aob
extends AbstractAction {
    final /* synthetic */ etb aLL;

    aob(etb etb2) {
        this.aLL = etb2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)etb.a(this.aLL).getSelectedItem();
        SFPaperdollConstants$MaterialPriorityLevels sFPaperdollConstants$MaterialPriorityLevels = SFPaperdollConstants$MaterialPriorityLevels.getMaterialPriorityLevel(string);
        if (sFPaperdollConstants$MaterialPriorityLevels == null) {
            dkh.c(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() PriorityLevel is null.");
            return;
        }
        String string2 = etb.b(this.aLL).getText();
        if (string2 == null || string2.trim().equals("")) {
            dkh.c(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() MaterialID is invalid.");
            return;
        }
        int n2 = Integer.parseInt(string2);
        if (n2 < 0) {
            dkh.c(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() MaterialID is invalid.");
            return;
        }
        String string3 = etb.c(this.aLL).getText();
        if (string3 == null || string3.trim().equals("")) {
            dkh.c(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() TextureName is invalid.");
            return;
        }
        String string4 = etb.d(this.aLL).getText();
        if (string4 == null || string4.trim().equals("")) {
            dkh.c(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() ShaderName is invalid.");
            return;
        }
        etb.e(this.aLL).a(sFPaperdollConstants$MaterialPriorityLevels);
        etb.e(this.aLL).mZ().p(n2);
        etb.e(this.aLL).mZ().a(new String[]{string3});
        etb.e(this.aLL).na().p(n2);
        etb.e(this.aLL).na().setShaderName(string4);
        etb.f(this.aLL).aXm();
    }
}

