// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;

class bbq {
    TreeMap ial;

    bbq(bbn bbn2) {
    }

    private SFMovementSpeedInfo agw(String string) {
        if (this.ial == null) {
            return null;
        }
        return (SFMovementSpeedInfo)this.ial.get(string);
    }

    private SFMovementSpeedInfo agx(String string) {
        SFMovementSpeedInfo sFMovementSpeedInfo;
        if (this.ial == null) {
            this.ial = ner.rzt();
        }
        if ((sFMovementSpeedInfo = (SFMovementSpeedInfo)this.ial.get(string)) == null) {
            sFMovementSpeedInfo = new SFMovementSpeedInfo();
            this.ial.put(string, sFMovementSpeedInfo);
        }
        return sFMovementSpeedInfo;
    }

    SFMovementSpeedInfo agy(String string) {
        return this.agw(string);
    }

    Collection cqa() {
        if (this.ial == null) {
            return null;
        }
        return this.ial.values();
    }

    SFMovementSpeedInfo agz(String string) {
        return this.agx(string);
    }

    SFMovementSpeedInfo aha(String string) {
        if (this.ial == null) {
            return null;
        }
        SFMovementSpeedInfo sFMovementSpeedInfo = (SFMovementSpeedInfo)this.ial.remove(string);
        if (this.ial.size() == 0) {
            this.ial = null;
        }
        return sFMovementSpeedInfo;
    }

    void aap(Collection collection) {
        Set set2 = ner.rzl();
        set2.addAll(collection);
        if (this.ial == null) {
            this.ial = ner.rzt();
        }
        for (SFMovementSpeedInfo sFMovementSpeedInfo : set2) {
            this.ial.put(sFMovementSpeedInfo.ResourceName, sFMovementSpeedInfo);
        }
    }
}

