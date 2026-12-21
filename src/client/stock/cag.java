// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;

public class cag
extends caj {
    private List nxd = ner.rzj();

    @Override
    public int fhk() {
        return SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal();
    }

    public List fho() {
        return this.nxd;
    }

    public int[] fhp() {
        int[] nArray = new int[this.nxd.size()];
        for (int i = 0; i < this.nxd.size(); ++i) {
            int n = SFGamelogicInfo.sby().arm((String)this.nxd.get(i));
            if (n == -1) {
                return null;
            }
            nArray[i] = n;
        }
        return nArray;
    }

    public void aab(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            String string = sFQuestDefinition$SFResourceAndQuantityArray[i].ResourceName;
            this.nxd.add(string);
        }
    }
}

