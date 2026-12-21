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
    private nlg NameUtterance = null;
    public String QuestStartText = "";
    private nlg QuestStartTextUtterance = null;
    public String QuestStartSourceSpecialEffect = "";
    public String QuestStartTargetSpecialEffect = "";
    public String QuestStartClientSpecialEffect = "";
    public String QuestEndText = "";
    private nlg QuestEndTextUtterance = null;
    public String QuestEndSourceSpecialEffect = "";
    public String QuestEndTargetSpecialEffect = "";
    public String QuestEndClientSpecialEffect = "";
    public String ShortDescription = "";
    private nlg ShortDescriptionUtterance = null;
    public String Filename = "";
    public String TileLocation = "";

    public nlg getNameUtterance() {
        if (this.NameUtterance == null) {
            this.NameUtterance = new nmc(this.Name);
        }
        return this.NameUtterance;
    }

    public nlg getQuestStartTextUtterance() {
        if (this.QuestStartTextUtterance == null) {
            this.QuestStartTextUtterance = new nmc(this.QuestStartText);
        }
        return this.QuestStartTextUtterance;
    }

    public nlg getQuestEndTextUtterance() {
        if (this.QuestEndTextUtterance == null) {
            this.QuestEndTextUtterance = new nmc(this.QuestEndText);
        }
        return this.QuestEndTextUtterance;
    }

    public nlg getShortDescriptionUtterance() {
        if (this.ShortDescriptionUtterance == null) {
            this.ShortDescriptionUtterance = new nmc(this.ShortDescription);
        }
        return this.ShortDescriptionUtterance;
    }

    public int compareTo(Object object) {
        assert (object instanceof SFQuestDefinition);
        return this.Filename.compareTo(((SFQuestDefinition)object).Filename);
    }

    public String toString() {
        return this.Filename + "|, Type [" + this.Type.name() + "], Name [" + this.Name + "]";
    }
}

