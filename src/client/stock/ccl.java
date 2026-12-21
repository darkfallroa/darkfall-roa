// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ccl
extends cck {
    private int nxt = -1;

    @Override
    public int fkq() {
        return SFTaskDefinition$TaskTypes.USE_SKILL_ON_OBJECT_TASK.ordinal();
    }

    public int getSkillResourceType() {
        return this.nxt;
    }

    public void bai(int n) {
        this.nxt = n;
    }

    public void aaa(SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray, int n) {
        assert (sFTaskStage$SFResourceAndQuantityArray != null);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (SFTaskStage$SFResourceAndQuantity sFTaskStage$SFResourceAndQuantity : sFTaskStage$SFResourceAndQuantityArray) {
            if (!sFListItemTree.aje(sFTaskStage$SFResourceAndQuantity.ResourceName)) {
                // empty if block
            }
            this.nxj.put(sFTaskStage$SFResourceAndQuantity.ResourceName, n);
        }
    }

    public int als(String string) {
        if (this.nxj.isEmpty()) {
            return 0;
        }
        int n = 0;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (String string2 : this.nxj.keySet()) {
            int n2 = sFListItemTree.arm(string2);
            int n3 = sFListItemTree.arm(string);
            if (!SFGamelogicInfo.sby().adz(n3, n2)) continue;
            n += ((Integer)this.nxj.get(string2)).intValue();
        }
        return n;
    }

    public boolean bbj(int n) {
        if (this.nxj.isEmpty()) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (String string : this.nxj.keySet()) {
            int n2 = sFListItemTree.arm(string);
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public void bad(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (String string : this.nxj.keySet()) {
            int n2 = sFListItemTree.arm(string);
            if (!sFListItemTree.adz(n, n2)) continue;
            Integer n3 = (Integer)this.nxj.get(string);
            this.nxj.put(string, n3 == null ? 1 : n3 + 1);
            return;
        }
    }

    public Map fhs() {
        return this.nxj;
    }
}

