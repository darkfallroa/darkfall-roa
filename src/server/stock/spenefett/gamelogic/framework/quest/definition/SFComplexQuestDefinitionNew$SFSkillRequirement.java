// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;

@XStreamAlias(value="SFSkillRequirement")
public class SFComplexQuestDefinitionNew$SFSkillRequirement {
    public String SkillName;
    public float MinLevel;
    final /* synthetic */ SFComplexQuestDefinitionNew QV;

    public SFComplexQuestDefinitionNew$SFSkillRequirement(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        this.QV = sFComplexQuestDefinitionNew;
    }
}

