// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;

public class jlw
extends kss {
    private List jKh = kvs.cgy();

    @Override
    public int IF() {
        return SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal();
    }

    public List bSn() {
        return this.jKh;
    }

    public int[] bSo() {
        int[] nArray = new int[this.jKh.size()];
        for (int i2 = 0; i2 < this.jKh.size(); ++i2) {
            int n2 = hsj.bvJ().getType((String)this.jKh.get(i2));
            if (n2 == -1) {
                return null;
            }
            nArray[i2] = n2;
        }
        return nArray;
    }

    public void c(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            String string = sFQuestDefinition$SFResourceAndQuantityArray[i2].ResourceName;
            this.jKh.add(string);
        }
    }
}

