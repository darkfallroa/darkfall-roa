// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;

public class cch
extends cck {
    private Map nxj = ner.rzk();
    private boolean ogb = false;

    @Override
    public int fkq() {
        return SFTaskDefinition$TaskTypes.DISCOVERY_TASK.ordinal();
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
            int n2 = SFGamelogicInfo.sby().arm(string);
            this.nxj.put(n2, n);
        }
    }

    public boolean fkt() {
        return this.ogb;
    }

    public void akk(boolean bl) {
        this.ogb = bl;
    }
}

