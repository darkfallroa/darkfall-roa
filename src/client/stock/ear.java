// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.task.SFTaskStage;

class ear
implements Comparator {
    ear(eap eap2) {
    }

    public int aaa(SFTaskStage sFTaskStage, SFTaskStage sFTaskStage2) {
        return sFTaskStage.compareTo(sFTaskStage2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFTaskStage)object, (SFTaskStage)object2);
    }
}

