// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import spenefett.tools.xmleditor.SFXMLVerifierPropertyView;
import spenefett.util.SFDarkfallConfig;

public class ncq
implements ItemListener {
    final /* synthetic */ SFXMLVerifierPropertyView bonp;

    public ncq(SFXMLVerifierPropertyView sFXMLVerifierPropertyView) {
        this.bonp = sFXMLVerifierPropertyView;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        SFDarkfallConfig.bplc = this.bonp.bomu.isSelected();
        SFDarkfallConfig.bpb(this.bonp.bomu.isSelected());
        nhv.aav(0, "SFXMLVerifierPropertyView", "S_UseTestSkillsCheckBox.itemStateChanged() DirServerSkill='" + SFDarkfallConfig.bpuv + "'");
    }
}

