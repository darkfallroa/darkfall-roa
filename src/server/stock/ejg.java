// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ejg {
    public static void a(float f2, SFGUID sFGUID, exv exv2, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return;
        }
        bmi bmi2 = (bmi)exv2.a(1039, sFGUID2, sFGUID);
        bmi2.aDQ = 2;
        bmi2.Rotation = new jei(0.0f, f2, 0.0f);
        exv2.w(bmi2);
    }

    public static void a(SFVector3 sFVector3, SFGUID sFGUID, exv exv2, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return;
        }
        if (exv2 == null) {
            return;
        }
        if (sFGUID2 == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        bmi bmi2 = (bmi)exv2.a(1039, sFGUID2, sFGUID);
        bmi2.aDQ = 1;
        bmi2.Position = sFVector3.createCopy();
        exv2.y(bmi2);
    }

    public static void a(SFGUID sFGUID, int n2, int n3, boolean bl2, exv exv2, SFGUID sFGUID2) {
        cgs cgs2 = (cgs)exv2.a(4617, sFGUID2, sFGUID);
        cgs2.ConfigType = 3;
        cgs2.aYJ = new boolean[6];
        cgs2.aYJ[n3] = true;
        cgs2.dDN = bl2;
        cgs2.SkillType = n2;
        exv2.w(cgs2);
    }

    public static void a(SFGUID sFGUID, int n2, exv exv2, SFGUID sFGUID2) {
        aow aow2 = (aow)exv2.a(4618, sFGUID2, sFGUID);
        aow2.SkillType = n2;
        exv2.w(aow2);
    }

    public static void a(SFGUID sFGUID, exv exv2, SFGUID sFGUID2) {
        cgs cgs2 = (cgs)exv2.a(4617, sFGUID2, sFGUID);
        cgs2.SkillType = arc.aQQ;
        exv2.w(cgs2);
    }

    public static void b(SFGUID sFGUID, int n2, int n3, boolean bl2, exv exv2, SFGUID sFGUID2) {
        kfh kfh2 = (kfh)exv2.a(4619, sFGUID2, sFGUID);
        kfh2.ConfigType = 3;
        kfh2.aYJ = new boolean[6];
        kfh2.aYJ[n3] = true;
        kfh2.dDN = bl2;
        kfh2.SkillType = n2;
        exv2.w(kfh2);
    }

    public static void b(SFGUID sFGUID, exv exv2, SFGUID sFGUID2) {
        cgs cgs2 = (cgs)exv2.a(4617, sFGUID2, sFGUID);
        cgs2.SkillType = arc.aQT;
        exv2.w(cgs2);
    }

    public static void c(SFGUID sFGUID, exv exv2, SFGUID sFGUID2) {
        aow aow2 = (aow)exv2.a(4618, sFGUID2, sFGUID);
        aow2.SkillType = arc.aQT;
        exv2.w(aow2);
    }
}

