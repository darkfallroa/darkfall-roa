// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.util.SFGamelogicInfo;

public class ccg
extends cck {
    private Map nxj = ner.rzk();
    private int[] RequiredTasks = new int[0];
    private boolean ofz = false;

    public ccg() {
        SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(this.fla());
        this.RequiredTasks = sFSimpleTaskDefinition.RequiredTasks;
    }

    @Override
    public int fkq() {
        return SFTaskDefinition$TaskTypes.CREATE_OBJECT_TASK.ordinal();
    }

    public Map fhs() {
        return this.nxj;
    }

    public void aaa(SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray) {
        assert (sFTaskStage$SFResourceAndQuantityArray != null);
        for (SFTaskStage$SFResourceAndQuantity sFTaskStage$SFResourceAndQuantity : sFTaskStage$SFResourceAndQuantityArray) {
            String string = sFTaskStage$SFResourceAndQuantity.ResourceName;
            if (!SFGamelogicInfo.sby().aje(string)) {
                // empty if block
            }
            int n = SFGamelogicInfo.sby().arm(string);
            this.nxj.put(n, 0);
        }
    }

    @Override
    public int[] fkr() {
        return this.RequiredTasks;
    }

    public boolean fks() {
        return this.ofz;
    }

    public void akj(boolean bl) {
        this.ofz = bl;
    }
}

