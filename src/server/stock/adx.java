// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;

public class adx {
    public int ID;
    public SFQuestDefinition.QuestTypes Type;
    public String Name;
    public String Filename;
    private List ami = kvs.cgy();
    private List amj = kvs.cgy();
    final /* synthetic */ efk amk;

    public adx(efk efk2, SFQuestDefinition.QuestTypes questTypes, int n2) {
        this.amk = efk2;
        this.Type = questTypes;
        this.ID = n2;
    }

    public void bG(String string) {
        this.ami.add(string);
    }

    public void bH(String string) {
        this.amj.add(string);
    }

    public boolean uk() {
        return this.ami.isEmpty() && this.amj.isEmpty();
    }

    public List ul() {
        return this.ami;
    }

    public List um() {
        return this.amj;
    }

    static /* synthetic */ List a(adx adx2) {
        return adx2.ami;
    }

    static /* synthetic */ List b(adx adx2) {
        return adx2.amj;
    }
}

