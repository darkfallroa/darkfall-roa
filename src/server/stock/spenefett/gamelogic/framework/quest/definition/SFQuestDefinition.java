// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

@XStreamAlias(value="SFQuestDefinition")
public abstract class SFQuestDefinition
implements Comparable {
    public static final String TILE_NAME_START = "{$";
    public static final String TILE_NAME_END = "}";
    public SFQuestDefinition$QuestTypes Type;
    public int ID;
    public String Name = "";
    public String QuestStartText = "";
    public String QuestStartSourceSpecialEffect = "";
    public String QuestStartTargetSpecialEffect = "";
    public String QuestStartClientSpecialEffect = "";
    public String QuestEndText = "";
    public String QuestEndSourceSpecialEffect = "";
    public String QuestEndTargetSpecialEffect = "";
    public String QuestEndClientSpecialEffect = "";
    public String ShortDescription = "";
    public String Filename = "";
    public String TileLocation = "";

    public int compareTo(Object object) {
        assert (object instanceof SFQuestDefinition);
        return this.Filename.compareTo(((SFQuestDefinition)object).Filename);
    }

    public String toString() {
        return this.Filename + "|, Type [" + this.Type.name() + "], Name [" + this.Name + "]";
    }
}

