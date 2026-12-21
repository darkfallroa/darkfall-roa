// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;

@XStreamAlias(value="SFResourceAndQuantity")
public class SFQuestDefinition$SFResourceAndQuantity {
    public String ResourceName;
    public int Amount;
    public int LeastTargets;
    public int ConsumedAmount;

    public SFQuestDefinition$SFResourceAndQuantity(SFQuestDefinition sFQuestDefinition) {
    }

    public SFQuestDefinition$SFResourceAndQuantity(SFQuestDefinition sFQuestDefinition, String string, int n, int n2) {
        this.ResourceName = string;
        this.Amount = n;
        this.LeastTargets = n2;
    }
}

