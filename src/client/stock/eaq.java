// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.task.SFComplexTaskDefinition;

class eaq
implements Comparator {
    eaq() {
    }

    public int aaa(SFComplexTaskDefinition sFComplexTaskDefinition, SFComplexTaskDefinition sFComplexTaskDefinition2) {
        return sFComplexTaskDefinition.SubTaskID - sFComplexTaskDefinition2.SubTaskID;
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFComplexTaskDefinition)object, (SFComplexTaskDefinition)object2);
    }
}

