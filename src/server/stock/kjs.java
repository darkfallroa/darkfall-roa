// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kjs {
    public final ezn qZ;
    public final SFGUID UG;
    public final boolean kyB;
    int ipt = 0;

    kjs(ezn ezn2, SFGUID sFGUID) {
        this.qZ = ezn2;
        this.UG = sFGUID;
        this.kyB = bvd.dP(sFGUID) || bvd.dQ(sFGUID);
    }

    public String toString() {
        return "[OSGUID " + this.UG + ", CreatureOS " + this.kyB + ", RefCount=" + this.ipt + "]";
    }
}

