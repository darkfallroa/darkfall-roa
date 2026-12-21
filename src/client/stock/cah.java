// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;

public class cah
extends caj {
    private Map nxe = ner.rzk();
    private boolean nxf = false;
    private boolean nxg = false;
    private boolean nxh = false;

    @Override
    public int fhk() {
        return SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal();
    }

    public boolean fhm() {
        return this.nxf;
    }

    public void ajz(boolean bl) {
        this.nxf = bl;
    }

    public Map fhq() {
        return this.nxe;
    }

    public void aac(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        assert (sFQuestDefinition$SFResourceAndQuantityArray != null);
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n = SFGamelogicInfo.sby().arm(string);
            if (n == -1) {
                assert (false);
                return;
            }
            this.nxe.put(n, 0);
        }
    }

    public boolean baa(int n) {
        for (Integer n2 : this.nxe.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public int bab(int n) {
        for (Integer n2 : this.nxe.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return (Integer)this.nxe.get(n2);
        }
        assert (false) : "getCreateObjectCounter : Already Checked,So Can Not Be No Entry In Map At This Point";
        return 0;
    }

    public void acr(int n, int n2) {
        for (Integer n3 : this.nxe.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n3)) continue;
            this.nxe.put(n3, n2);
            return;
        }
    }

    public String bac(int n) {
        for (Integer n2 : this.nxe.keySet()) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return SFResourceConstants.brt(n2);
        }
        assert (false) : "getCreateObjectName : Already Checked,So Can Not Be No Entry In Map At This Point";
        return "Generic Item";
    }

    public boolean fhn() {
        return this.nxg;
    }

    public void aka(boolean bl) {
        this.nxg = bl;
    }

    public boolean fhr() {
        return this.nxh;
    }

    public void akb(boolean bl) {
        this.nxh = bl;
    }
}

