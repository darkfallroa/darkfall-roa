// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

class juv
extends MouseAdapter {
    final /* synthetic */ clw cFm;

    juv(clw clw2) {
        this.cFm = clw2;
    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {
        if (clw.a((clw)this.cFm).Type == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST) {
            ((SFSimpleQuestDefinitionNew)clw.a((clw)this.cFm)).OverrideTextProgression = clw.b(this.cFm).isSelected();
        }
    }
}

