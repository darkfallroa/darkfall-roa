// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;

public class caf
extends caj {
    private Map nwz = ner.rzk();
    private boolean nxa = false;
    private boolean nxb = false;

    @Override
    public int fhk() {
        return SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal();
    }

    public Map fhl() {
        return this.nwz;
    }

    public void aaa(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        assert (sFQuestDefinition$SFResourceAndQuantityArray != null);
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n = SFGamelogicInfo.sby().arm(string);
            assert (n != -1) : "Invalid Resourcename [" + string + "]";
            if (n == -1) continue;
            this.nwz.put(n, 0);
        }
    }

    public boolean azx(int n) {
        for (Integer n2 : this.nwz.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public int azy(int n) {
        for (Integer n2 : this.nwz.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return (Integer)this.nwz.get(n2);
        }
        assert (false) : "getCreateObjectCounter : Already Checked,So Can Not Be No Entry In Map At This Point";
        return 0;
    }

    public void acq(int n, int n2) {
        for (Integer n3 : this.nwz.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n3)) continue;
            this.nwz.put(n3, n2);
            return;
        }
    }

    public String azz(int n) {
        for (Integer n2 : this.nwz.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return SFResourceConstants.brt(n2);
        }
        assert (false) : "getCreateObjectName : Already Checked,So Can Not Be No Entry In Map At This Point";
        return "Generic Item";
    }

    public boolean fhm() {
        return this.nxa;
    }

    public void ajz(boolean bl) {
        this.nxa = bl;
    }

    public boolean fhn() {
        return this.nxb;
    }

    public void aka(boolean bl) {
        this.nxb = bl;
    }
}

