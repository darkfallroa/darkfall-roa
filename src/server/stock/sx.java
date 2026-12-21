// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class sx {
    public final SFGUID mv;
    public SFGUID my;
    public final boolean OA;
    public SFGUID OB = null;
    private final aer[] OC;
    final /* synthetic */ cdc OD;

    sx(cdc cdc2, SFGUID sFGUID, SFGUID sFGUID2, aer[] aerArray) {
        this.OD = cdc2;
        this.mv = sFGUID;
        this.OA = sFGUID2 == null;
        this.my = sFGUID2;
        this.OC = aerArray;
    }

    public String toString() {
        return "[GUID=" + this.mv + ", PSOGUID=" + this.my + ", AINode=" + this.OA + " POGUID=" + this.OB + "]";
    }
}

