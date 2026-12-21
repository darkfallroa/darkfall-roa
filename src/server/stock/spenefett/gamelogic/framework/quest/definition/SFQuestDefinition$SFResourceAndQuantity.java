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
    final /* synthetic */ SFQuestDefinition eDh;

    public SFQuestDefinition$SFResourceAndQuantity(SFQuestDefinition sFQuestDefinition) {
        this.eDh = sFQuestDefinition;
    }

    public SFQuestDefinition$SFResourceAndQuantity(SFQuestDefinition sFQuestDefinition, String string, int n2, int n3) {
        this.eDh = sFQuestDefinition;
        this.ResourceName = string;
        this.Amount = n2;
        this.LeastTargets = n3;
    }
}

