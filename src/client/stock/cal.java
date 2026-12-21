// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.util.SFGamelogicInfo;

public class cal
extends caj {
    private int nxt = -1;
    private int nxu = -1;
    private int nxv = 0;
    private boolean nxw = false;

    public void bad(int n) {
        if (SFGamelogicInfo.sby().adz(n, this.nxu)) {
            ++this.nxv;
            return;
        }
    }

    public void alx(int n) {
        this.nxv = n;
    }

    public boolean fid() {
        return this.nxw;
    }

    public void akh(boolean bl) {
        this.nxw = bl;
    }

    public int getScore() {
        return this.nxv;
    }

    @Override
    public int fhk() {
        return SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal();
    }

    public int getSkillResourceType() {
        return this.nxt;
    }

    public void bai(int n) {
        this.nxt = n;
    }

    public boolean acs(int n, int n2) {
        boolean bl = SFGamelogicInfo.sby().adz(n2, this.nxu);
        boolean bl2 = SFGamelogicInfo.sbz().adz(n, this.nxt);
        return bl && bl2;
    }

    public int fie() {
        return this.nxu;
    }

    public void baj(int n) {
        this.nxu = n;
    }
}

