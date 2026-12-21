// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ccj
extends cck {
    private boolean ogf = false;
    private int nxt = -1;

    @Override
    public int fkq() {
        return SFTaskDefinition$TaskTypes.KILL_TASK.ordinal();
    }

    public int getSkillResourceType() {
        return this.nxt;
    }

    public void bai(int n) {
        this.nxt = n;
    }

    public boolean fkv() {
        return this.nxt > -1;
    }

    public Map fhs() {
        return this.nxj;
    }

    public void aaa(SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray, int n) {
        assert (sFTaskStage$SFResourceAndQuantityArray != null);
        for (SFTaskStage$SFResourceAndQuantity sFTaskStage$SFResourceAndQuantity : sFTaskStage$SFResourceAndQuantityArray) {
            String string = sFTaskStage$SFResourceAndQuantity.ResourceName;
            if (!SFGamelogicInfo.sby().aje(string)) continue;
            this.nxj.put(sFTaskStage$SFResourceAndQuantity.ResourceName, n);
        }
    }

    public void bad(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (Map.Entry entry : this.nxj.entrySet()) {
            int n2 = sFListItemTree.arm((String)entry.getKey());
            if (!sFListItemTree.adz(n, n2)) continue;
            entry.setValue((Integer)entry.getValue() + 1);
        }
    }

    public int baf(int n) {
        if (this.nxj.isEmpty()) {
            return 0;
        }
        int n2 = 0;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (Map.Entry entry : this.nxj.entrySet()) {
            int n3 = sFListItemTree.arm((String)entry.getKey());
            if (!sFListItemTree.adz(n, n3)) continue;
            n2 += ((Integer)entry.getValue()).intValue();
        }
        return n2;
    }

    public int bag(int n) {
        if (this.nxj.isEmpty()) {
            return -1;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (String string : this.nxj.keySet()) {
            int n2 = sFListItemTree.arm(string);
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return n2;
        }
        return -1;
    }

    public boolean fhu() {
        return this.ogf;
    }

    public void akc(boolean bl) {
        this.ogf = bl;
    }

    public boolean bae(int n) {
        if (this.nxj.isEmpty()) {
            return false;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (String string : this.nxj.keySet()) {
            int n2 = sFListItemTree.arm(string);
            if (!sFListItemTree.adz(n, n2)) continue;
            return true;
        }
        return false;
    }
}

