// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kam {
    public static void a(ldt[] ldtArray, SFGUID sFGUID, exv exv2, SFGUID sFGUID2) {
        ldt[] ldtArray2 = new ldt[ldtArray.length];
        for (int i2 = 0; i2 < ldtArray2.length; ++i2) {
            ldtArray2[i2] = new ldt();
            ldtArray2[i2].Direction = new SFVector3(ldtArray[i2].Direction);
            ldtArray2[i2].kq = ldtArray[i2].kq;
            ldtArray2[i2].Position = new SFVector3(ldtArray[i2].Position);
            ldtArray2[i2].Speed = ldtArray[i2].Speed;
        }
        cgs cgs2 = (cgs)exv2.a(4617, sFGUID2, sFGUID);
        cgs2.ConfigType = 64;
        cgs2.aGP = ldtArray2;
        cgs2.SkillType = arc.aQP;
        exv2.w(cgs2);
    }

    public static void d(SFGUID sFGUID, exv exv2, SFGUID sFGUID2) {
        aow aow2 = (aow)exv2.a(4618, sFGUID2, sFGUID);
        aow2.SkillType = arc.aQP;
        exv2.w(aow2);
    }
}

