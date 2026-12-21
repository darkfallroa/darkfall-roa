// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

class kvi
implements ItemListener {
    final /* synthetic */ jsg bjX;

    kvi(jsg jsg2) {
        this.bjX = jsg2;
    }

    @Override
    public void itemStateChanged(ItemEvent itemEvent) {
        hip.iej = jsg.l(this.bjX).isSelected();
        hip.lh(jsg.l(this.bjX).isSelected());
        dkh.c(0, "SFXMLVerifierPropertyView", "S_UseTestSkillsCheckBox.itemStateChanged() DirServerSkill='" + hip.iiF + "'");
    }
}

