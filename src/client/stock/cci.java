// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cci
extends cck {
    private boolean ogd = false;

    @Override
    public int fkq() {
        return SFTaskDefinition$TaskTypes.GATHER_TASK.ordinal();
    }

    public Map fhs() {
        return this.nxj;
    }

    public void aaa(SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray, int n) {
        assert (sFTaskStage$SFResourceAndQuantityArray != null);
        for (SFTaskStage$SFResourceAndQuantity sFTaskStage$SFResourceAndQuantity : sFTaskStage$SFResourceAndQuantityArray) {
            String string = sFTaskStage$SFResourceAndQuantity.ResourceName;
            if (!SFGamelogicInfo.sby().aje(string)) {
                // empty if block
            }
            this.nxj.put(string, n);
        }
    }

    public void acu(int n, int n2) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (Map.Entry entry : this.nxj.entrySet()) {
            int n3 = sFListItemTree.arm((String)entry.getKey());
            if (!sFListItemTree.adz(n, n3)) continue;
            entry.setValue((Integer)entry.getValue() + n2);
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

    public boolean bbg(int n) {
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

    public boolean fku() {
        return this.ogd;
    }

    public void akl(boolean bl) {
        this.ogd = bl;
    }
}

