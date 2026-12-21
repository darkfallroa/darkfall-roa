// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;

class mza
extends AbstractAction {
    final /* synthetic */ myz bofa;

    mza(myz myz2) {
        this.bofa = myz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)this.bofa.boeh.getSelectedItem();
        SFPaperdollConstants$MaterialPriorityLevels sFPaperdollConstants$MaterialPriorityLevels = SFPaperdollConstants$MaterialPriorityLevels.getMaterialPriorityLevel(string);
        if (sFPaperdollConstants$MaterialPriorityLevels == null) {
            nhv.aav(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() PriorityLevel is null.");
            return;
        }
        String string2 = this.bofa.boei.getText();
        if (string2 == null || string2.trim().equals("")) {
            nhv.aav(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() MaterialID is invalid.");
            return;
        }
        int n = Integer.parseInt(string2);
        if (n < 0) {
            nhv.aav(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() MaterialID is invalid.");
            return;
        }
        String string3 = this.bofa.boej.getText();
        if (string3 == null || string3.trim().equals("")) {
            nhv.aav(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() TextureName is invalid.");
            return;
        }
        String string4 = this.bofa.boek.getText();
        if (string4 == null || string4.trim().equals("")) {
            nhv.aav(5, "SFXMLPaperDollPropertyView.createMaterialShaderPairPane()", "actionPerformed() ShaderName is invalid.");
            return;
        }
        this.bofa.boew.aaa(sFPaperdollConstants$MaterialPriorityLevels);
        this.bofa.boew.grf().bgu(n);
        this.bofa.boew.grf().aar(new String[]{string3});
        this.bofa.boew.grg().bgu(n);
        this.bofa.boew.grg().setShaderName(string4);
        this.bofa.bnxs.rva();
    }
}

