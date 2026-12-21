// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;

public class ldc
extends kss {
    private Map kVi = kvs.cgz();
    private boolean kVj = false;
    private boolean kVk = false;

    @Override
    public int IF() {
        return SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal();
    }

    public Map ckv() {
        return this.kVi;
    }

    public void e(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        assert (sFQuestDefinition$SFResourceAndQuantityArray != null);
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n2 = hsj.bvJ().getType(string);
            assert (n2 != -1) : "Invalid Resourcename [" + string + "]";
            if (n2 == -1) continue;
            this.kVi.put(n2, 0);
        }
    }

    public boolean IQ(int n2) {
        for (Integer n3 : this.kVi.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return true;
        }
        return false;
    }

    public int IR(int n2) {
        for (Integer n3 : this.kVi.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return (Integer)this.kVi.get(n3);
        }
        assert (false) : "getCreateObjectCounter : Already Checked,So Can Not Be No Entry In Map At This Point";
        return 0;
    }

    public void ca(int n2, int n3) {
        for (Integer n4 : this.kVi.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n4)) continue;
            this.kVi.put(n4, n3);
            return;
        }
    }

    public String IS(int n2) {
        for (Integer n3 : this.kVi.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return lft.Jn(n3);
        }
        assert (false) : "getCreateObjectName : Already Checked,So Can Not Be No Entry In Map At This Point";
        return "Generic Item";
    }

    public boolean aLx() {
        return this.kVj;
    }

    public void hY(boolean bl2) {
        this.kVj = bl2;
    }

    public boolean aLz() {
        return this.kVk;
    }

    public void hZ(boolean bl2) {
        this.kVk = bl2;
    }
}

