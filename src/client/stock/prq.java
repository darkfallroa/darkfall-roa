// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

public class prq {
    public int ID;
    public SFQuestDefinition$QuestTypes Type;
    public String Name;
    public String Filename;
    List cbej = ner.rzj();
    List cbek = ner.rzj();

    public prq(pro pro2, SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes, int n) {
        this.Type = sFQuestDefinition$QuestTypes;
        this.ID = n;
    }

    public void bxp(String string) {
        this.cbej.add(string);
    }

    public void bxq(String string) {
        this.cbek.add(string);
    }

    public boolean ucp() {
        return this.cbej.isEmpty() && this.cbek.isEmpty();
    }

    public List ucq() {
        return this.cbej;
    }

    public List ucr() {
        return this.cbek;
    }
}

