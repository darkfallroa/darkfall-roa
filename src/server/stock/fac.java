// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;

public class fac
extends kss {
    private Map fTr = kvs.cgz();
    private boolean fTs = false;
    private boolean fTt = false;
    private boolean fTu = false;

    @Override
    public int IF() {
        return SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal();
    }

    public boolean aLx() {
        return this.fTs;
    }

    public void hY(boolean bl2) {
        this.fTs = bl2;
    }

    public Map aLy() {
        return this.fTr;
    }

    public void a(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        assert (sFQuestDefinition$SFResourceAndQuantityArray != null);
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n2 = hsj.bvJ().getType(string);
            if (n2 == -1) {
                assert (false);
                return;
            }
            this.fTr.put(n2, 0);
        }
    }

    public boolean sh(int n2) {
        for (Integer n3 : this.fTr.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return true;
        }
        return false;
    }

    public int si(int n2) {
        for (Integer n3 : this.fTr.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return (Integer)this.fTr.get(n3);
        }
        assert (false) : "getCreateObjectCounter : Already Checked,So Can Not Be No Entry In Map At This Point";
        return 0;
    }

    public void aS(int n2, int n3) {
        for (Integer n4 : this.fTr.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n4)) continue;
            this.fTr.put(n4, n3);
            return;
        }
    }

    public String sj(int n2) {
        for (Integer n3 : this.fTr.keySet()) {
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return lft.Jn(n3);
        }
        assert (false) : "getCreateObjectName : Already Checked,So Can Not Be No Entry In Map At This Point";
        return "Generic Item";
    }

    public boolean aLz() {
        return this.fTt;
    }

    public void hZ(boolean bl2) {
        this.fTt = bl2;
    }

    public boolean aLA() {
        return this.fTu;
    }

    public void ia(boolean bl2) {
        this.fTu = bl2;
    }
}

