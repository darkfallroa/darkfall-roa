// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hng
extends fhc {
    public static final int iqW = 1;
    public static final int iqX = 2;
    public static final int iqY = 3;
    public int iqZ = 0;
    public int SkillType = 0;

    hng() {
        super(12809);
    }

    public static hng b(sf sf2, SFGUID sFGUID, int n2, int n3) {
        hng hng2 = (hng)sf2.bR(12809);
        hng2.hD(sFGUID);
        hng2.iqZ = n2;
        hng2.SkillType = n3;
        return hng2;
    }
}

