// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bcv {
    public static void aaa(float f, SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return;
        }
        gdb gdb2 = (gdb)ekm2.aap(1039, sFGUID2, sFGUID);
        gdb2.afva = 2;
        gdb2.Rotation = new nir(0.0f, f, 0.0f);
        ekm2.abd(gdb2);
    }

    public static void aaa(SFVector3 sFVector3, SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return;
        }
        if (ekm2 == null) {
            return;
        }
        if (sFGUID2 == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        gdb gdb2 = (gdb)ekm2.aap(1039, sFGUID2, sFGUID);
        gdb2.afva = 1;
        gdb2.Position = sFVector3.createCopy();
        ekm2.abg(gdb2);
    }

    public static void aaa(SFVector3 sFVector3, float f, int n, SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return;
        }
        if (ekm2 == null) {
            return;
        }
        if (sFGUID2 == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        gdb gdb2 = (gdb)ekm2.aap(1039, sFGUID2, sFGUID);
        gdb2.afva = 3;
        gdb2.Position = sFVector3.createCopy();
        gdb2.Rotation = new nir(0.0f, f, 0.0f);
        gdb2.ipk = n;
        ekm2.abg(gdb2);
    }

    public static void aaa(SFGUID sFGUID, int n, int n2, boolean bl, ekm ekm2, SFGUID sFGUID2) {
        grh grh2 = (grh)ekm2.aap(4617, sFGUID2, sFGUID);
        grh2.ConfigType = 3;
        grh2.qjl = new boolean[6];
        grh2.qjl[n2] = true;
        grh2.xoj = bl;
        grh2.SkillType = n;
        ekm2.abd(grh2);
    }

    public static void aaa(SFGUID sFGUID, int n, ekm ekm2, SFGUID sFGUID2) {
        grj grj2 = (grj)ekm2.aap(4618, sFGUID2, sFGUID);
        grj2.SkillType = n;
        ekm2.abd(grj2);
    }

    public static void aab(SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        grh grh2 = (grh)ekm2.aap(4617, sFGUID2, sFGUID);
        grh2.SkillType = SFSkillConstants.vym;
        ekm2.abd(grh2);
    }

    public static void aab(SFGUID sFGUID, int n, int n2, boolean bl, ekm ekm2, SFGUID sFGUID2) {
        grl grl2 = (grl)ekm2.aap(4619, sFGUID2, sFGUID);
        grl2.ConfigType = 3;
        grl2.qjl = new boolean[6];
        grl2.qjl[n2] = true;
        grl2.xoj = bl;
        grl2.SkillType = n;
        ekm2.abd(grl2);
    }

    public static void aac(SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        grh grh2 = (grh)ekm2.aap(4617, sFGUID2, sFGUID);
        grh2.SkillType = SFSkillConstants.vyp;
        ekm2.abd(grh2);
    }

    public static void aad(SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        grj grj2 = (grj)ekm2.aap(4618, sFGUID2, sFGUID);
        grj2.SkillType = SFSkillConstants.vyp;
        ekm2.abd(grj2);
    }
}

