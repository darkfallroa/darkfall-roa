// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;

public class fvy
extends kss {
    private int tF = -1;
    private int tG = -1;
    private boolean ChainQuest = true;
    private int bxn = 0;
    private boolean gVT = false;

    public void uE(int n2) {
        if (hsj.bvJ().isDescendant(n2, this.tG)) {
            ++this.bxn;
            return;
        }
    }

    public void hc(int n2) {
        this.bxn = n2;
    }

    public boolean aWZ() {
        return this.gVT;
    }

    public void jj(boolean bl2) {
        this.gVT = bl2;
    }

    public int getScore() {
        return this.bxn;
    }

    @Override
    public int IF() {
        return SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal();
    }

    public int getSkillResourceType() {
        return this.tF;
    }

    public void aR(int n2) {
        this.tF = n2;
    }

    public boolean be(int n2, int n3) {
        boolean bl2 = hsj.bvJ().isDescendant(n3, this.tG);
        boolean bl3 = hsj.bvK().isDescendant(n2, this.tF);
        return bl2 && bl3;
    }

    public int ir() {
        return this.tG;
    }

    public void aS(int n2) {
        this.tG = n2;
    }

    public boolean isChainQuest() {
        return this.ChainQuest;
    }

    public void setChainQuest(boolean bl2) {
        this.ChainQuest = bl2;
    }
}

