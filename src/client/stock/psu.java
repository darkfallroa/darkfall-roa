// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class psu
extends MouseAdapter {
    final /* synthetic */ psb cblt;

    psu(psb psb2) {
        this.cblt = psb2;
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        if (this.cblt.cbkq.Type == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            ((SFSimpleQuestDefinitionNew)this.cblt.cbkq).OverrideTextProgression = this.cblt.cbgv.isSelected();
        }
    }
}

