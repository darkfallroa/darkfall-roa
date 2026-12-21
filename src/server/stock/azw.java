// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;

class azw {
    TreeMap brX;
    final /* synthetic */ ega brY;

    azw(ega ega2) {
        this.brY = ega2;
    }

    private SFMovementSpeedInfo dj(String string) {
        if (this.brX == null) {
            return null;
        }
        return (SFMovementSpeedInfo)this.brX.get(string);
    }

    private SFMovementSpeedInfo dk(String string) {
        SFMovementSpeedInfo sFMovementSpeedInfo;
        if (this.brX == null) {
            this.brX = kvs.cgJ();
        }
        if ((sFMovementSpeedInfo = (SFMovementSpeedInfo)this.brX.get(string)) == null) {
            sFMovementSpeedInfo = new SFMovementSpeedInfo();
            this.brX.put(string, sFMovementSpeedInfo);
        }
        return sFMovementSpeedInfo;
    }

    SFMovementSpeedInfo dl(String string) {
        return this.dj("" + string);
    }

    Collection Ho() {
        if (this.brX == null) {
            return null;
        }
        return this.brX.values();
    }

    SFMovementSpeedInfo dm(String string) {
        return this.dk("" + string);
    }

    SFMovementSpeedInfo dn(String string) {
        if (this.brX == null) {
            return null;
        }
        SFMovementSpeedInfo sFMovementSpeedInfo = (SFMovementSpeedInfo)this.brX.remove("" + string);
        if (this.brX.size() == 0) {
            this.brX = null;
        }
        return sFMovementSpeedInfo;
    }

    void e(Collection collection) {
        Set set = kvs.cgA();
        set.addAll(collection);
        if (this.brX == null) {
            this.brX = kvs.cgJ();
        }
        for (SFMovementSpeedInfo sFMovementSpeedInfo : set) {
            this.brX.put(sFMovementSpeedInfo.ResourceName, sFMovementSpeedInfo);
        }
    }
}

