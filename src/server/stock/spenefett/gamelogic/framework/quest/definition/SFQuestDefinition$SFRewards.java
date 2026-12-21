// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;

@XStreamAlias(value="Reward")
public class SFQuestDefinition$SFRewards {
    public String ResourceName;
    public int Amount;
    public float Probability;
    final /* synthetic */ SFQuestDefinition eDh;

    public SFQuestDefinition$SFRewards(SFQuestDefinition sFQuestDefinition) {
        this.eDh = sFQuestDefinition;
    }

    public SFQuestDefinition$SFRewards(SFQuestDefinition sFQuestDefinition, String string, int n2, float f2) {
        this.eDh = sFQuestDefinition;
        this.ResourceName = string;
        this.Amount = n2;
        this.Probability = f2;
    }
}

