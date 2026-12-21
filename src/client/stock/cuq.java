// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cuq {
    private static final float rot = 120.0f;
    private static boolean abf = false;
    private static final SFListItemTree rou = SFGamelogicInfo.sbv();
    private static final SFListItemTree rov = SFGamelogicInfo.sby();
    private static final float cnxv = 20.0f;
    private static final float cnxw = 100.0f;
    private static final float cnxx = 0.25f;

    private static boolean aae(css css2) {
        if (css2 == null) {
            nhv.aav(5, "SFPlayerFunction", "validateCreatureObject() CreatureObject is null.");
            return false;
        }
        if (css2.gvx() == null) {
            nhv.aav(5, "SFPlayerFunction", "validateCreatureObject() AttributeManager is null.");
            return false;
        }
        return true;
    }

    private static boolean aaa(cuu cuu2) {
        if (cuu2 == null) {
            nhv.aav(5, "SFPlayerFunction", "validatePlayerObject() PlayerObject is null.");
            return false;
        }
        if (cuu2.gvx() == null) {
            nhv.aav(5, "SFPlayerFunction", "validatePlayerObject() AttributeManager is null.");
            return false;
        }
        return true;
    }

    public static boolean aag(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return false;
        }
        float f = cux2.had().bzx(SFSkillConstants.wfi);
        if (f == 0.0f) {
            return false;
        }
        float f2 = 0.1f + 0.2f * f / 100.0f;
        boolean bl = niu.six().agu(f2);
        return bl;
    }

    public static float aaa(cuv cuv2, float f) {
        if (!cuq.aaa(cuv2)) {
            return f;
        }
        float f2 = cuv2.had().bzx(SFSkillConstants.vyk);
        return f *= 1.25f;
    }

    public static float aaa(int n, float f, deo deo2) {
        float f2 = f * deo2.fns();
        if (SFResourceConstants.bqt(n) || rov.adz(n, SFResourceConstants.ugo) || rov.adz(n, SFResourceConstants.ulo)) {
            if (deo2.igp() == SFResourceConstants.vis) {
                f2 += (f2 + f) * deo2.igk();
            }
        } else if (rov.adz(n, SFResourceConstants.ugn) && deo2.igp() == SFResourceConstants.vit) {
            f2 += (f2 + f) * deo2.igk();
        }
        return f2;
    }

    public static float aaa(cux cux2, int n, float f, deo deo2) {
        boolean bl;
        if (!cuq.aaa(cux2)) {
            return 0.0f;
        }
        float f2 = f * deo2.fns();
        if (rov.adz(n, SFResourceConstants.ujb)) {
            boolean bl2 = cux2.had().bzh(SFSkillConstants.wfx);
            if (bl2) {
                f2 += (f2 + f) * deo2.igk();
            }
        } else if (rov.adz(n, SFResourceConstants.ugo)) {
            boolean bl3 = cux2.had().bzh(SFSkillConstants.wfx);
            if (bl3) {
                f2 += (f2 + f) * deo2.igk();
            }
        } else if (!rov.adz(n, SFResourceConstants.uge) && rov.adz(n, SFResourceConstants.ugn) && (bl = cux2.had().bzh(SFSkillConstants.wgj))) {
            f2 += (f2 + f) * deo2.igk();
        }
        return f2;
    }

    public static float aab(cuv cuv2, float f) {
        if (!cuq.aaa(cuv2)) {
            return f;
        }
        float f2 = 100.0f;
        return f *= 1.1f + 0.2f * f2 / 100.0f;
    }

    public static float aaa(cux cux2, float f) {
        if (!cuq.aaa(cux2)) {
            return f;
        }
        float f2 = 100.0f;
        return f *= 1.0f - 0.3f * f2 / 100.0f;
    }

    public static float aaa(css css2, float f) {
        if (!cuq.aae(css2)) {
            return 0.0f;
        }
        if (f < 0.0f) {
            f *= -1.0f;
        }
        float f2 = css2.gvx().adf(384);
        float f3 = f * 0.1f;
        float f4 = 0.0f;
        f4 = f2 >= f3 ? (f3 *= 1.5f) : f2;
        return -f4;
    }

    public static float aaa(cux cux2, int n) {
        if (!cuq.aaa(cux2)) {
            return 0.0f;
        }
        float f = SFResourceConstants.adw(n, 9856);
        if (f == 0.0f) {
            nhv.aav(5, "SFPlayerFunction", "computeNourishmentDuration() NourishmentDuration is invalid for '" + rov.dww(n) + "'");
            f = 1.0f;
        }
        float f2 = f;
        float f3 = cux2.had().bzx(SFSkillConstants.wga);
        float f4 = 100.0f;
        if (!SFResourceConstants.btb(n) && f3 > 0.0f) {
            f2 += f * (0.1f + 0.4f * (f3 / 100.0f));
        }
        return f2;
    }

    public static float aab(css css2, float f) {
        if (!cuq.aae(css2)) {
            return 0.0f;
        }
        float f2 = 6.0f * nhd.aax(1.0f - f, 0.0f, 1.0f);
        return f2;
    }

    public static float aaa(cuu cuu2, int n) {
        float f;
        float f2;
        boolean bl;
        if (!cuq.aaa(cuu2)) {
            return 0.0f;
        }
        float f3 = 0.0f;
        if ((rou.adz(n, bsb.mpf) || rou.adz(n, bsb.mpg) || rou.adz(n, bsb.mph) || rou.adz(n, bsb.mpi) || rou.adz(n, bsb.mpj) || rou.adz(n, bsb.mpk)) && (bl = cuu2.had().bzh(SFSkillConstants.wfu))) {
            f3 += 1.5f;
        }
        if ((rou.adz(n, bsb.mpw) || rou.adz(n, bsb.mqk) || rou.adz(n, bsb.mqo) || rou.adz(n, bsb.mpm)) && (bl = cuu2.had().bzh(SFSkillConstants.wgi))) {
            f3 += 1.5f;
        }
        if (rou.adz(n, bsb.mpn) && (f2 = cuu2.had().bzx(SFSkillConstants.wfj)) > 0.0f) {
            f = 0.5f * f2 / 100.0f;
            f3 += f;
        }
        if (rou.adz(n, bsb.mpq)) {
            float f4 = 100.0f;
            f = 0.1f + 0.4f * f4 / 100.0f;
            f3 += f;
        }
        return f3;
    }

    public static float aaa(cuu cuu2, float f) {
        if (!cuq.aaa(cuu2)) {
            return f;
        }
        float f2 = cuu2.had().bzx(SFSkillConstants.vyx);
        float f3 = cuu2.had().bzx(SFSkillConstants.wgd);
        float f4 = f * 1.05f;
        if (f3 > 0.0f) {
            f4 += f * 0.26f;
        }
        return f4;
    }

    public static float aak(cuv cuv2) {
        float f = 100.0f;
        if (!cuq.aaa(cuv2)) {
            return f;
        }
        float f2 = 1.0f + cuv2.had().bzx(SFSkillConstants.wfz) / 25.0f;
        float f3 = 10.0f;
        float f4 = 0.0f;
        if (cuv2.haf().aad(SFSkillExtension$ExtensionType.MASTER_SCOUT)) {
            f4 = 15.0f;
        }
        float f5 = (f + f3 + f4) * f2;
        return f5;
    }

    public static float bfm(float f) {
        if (f <= 20.0f || f >= 100.0f) {
            return f;
        }
        float f2 = 80.0f;
        float f3 = (float)Math.pow(20.0, 0.25);
        float f4 = (float)Math.pow(100.0, 0.25);
        return 20.0f + 80.0f * ((float)Math.pow(f, 0.25) - f3) / (f4 - f3);
    }

    public static void aah(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        if (cux2.hgt()) {
            return;
        }
        float f = 100.0f;
        float f2 = (int)(cuq.bfm(cux2.gvx().adf(192)) / 2.0f);
        float f3 = (int)(cuq.bfm(cux2.gvx().adf(224)) / 2.0f);
        float f4 = 100.0f + f + f2 + f3;
        cux2.gvx().aac(1506, f4);
    }

    public static void aai(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = 120.0f;
        cux2.gvx().aac(162, f);
    }

    public static void aaj(cux cux2) {
        float f;
        if (!cuq.aaa(cux2)) {
            return;
        }
        if (cux2.hgt()) {
            float f2;
            float f3 = cux2.gvx().add(352);
            float f4 = cux2.gvx().adf(354);
            float f5 = cux2.gvx().add(208);
            float f6 = cux2.gvx().adf(208);
            float f7 = cux2.gvx().add(224);
            float f8 = cux2.gvx().adf(224);
            aga aga2 = cux2.gvx().adh(208);
            aga aga3 = cux2.gvx().adh(224);
            float f9 = aga2.aov();
            float f10 = aga3.aov();
            float f11 = (f4 + cux2.gvx().cax) / (f9 + f10);
            float f12 = f3 / (f5 + f7);
            float f13 = f11 / f12;
            float f14 = (f6 + f8) * (f13 * (f3 / (f5 + f7)));
            cux2.gvx().cax += f4 - f14;
            if (f14 < f4 && f14 < f4 - (f2 = f4 / 10.0f)) {
                f14 = f4 - f2;
            }
            cux2.gvx().aac(354, f14);
            f2 = cux2.gvx().adf(352);
            if (f4 < f14) {
                float f15 = f4 - f2;
                cux2.gvx().aac(352, f14 - f15);
            }
            return;
        }
        float f16 = cuq.bfm(cux2.gvx().adf(208));
        float f17 = cuq.bfm(cux2.gvx().adf(224));
        if (f17 > (f = cux2.gvx().adc(224))) {
            f17 = (float)((int)f17) + (f17 - f) / 2.0f;
        }
        float f18 = f17;
        float f19 = 0.0f;
        if (cux2.had().bzh(SFSkillConstants.wfw)) {
            f19 = 10.0f;
        }
        float f20 = 0.0f;
        if (cux2.had().bzh(SFSkillConstants.wff)) {
            f20 = 10.0f;
        }
        float f21 = 200.0f + f16 + f18 + f19 + f20;
        cux2.gvx().aac(354, f21);
    }

    public static void aak(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = 120.0f;
        cux2.gvx().aac(178, f);
    }

    public static void aal(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = 0.0f;
        if (cux2.bes() != null && cux2.had().bzh(SFSkillConstants.wgk) && SFGamelogicInfo.sby().adz(cux2.bes().axs(), SFResourceConstants.ueq)) {
            f = 15.0f;
        }
        float f2 = 400.0f + f;
        if (cux2.bes() != null && cux2.bes().bas()) {
            f2 = 350.0f + f;
        }
        cux2.hag().fgb().ahi(f2);
    }

    public static void aam(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        if (cux2.hgt()) {
            float f = cux2.gvx().add(384);
            float f2 = cux2.gvx().adc(176);
            float f3 = cux2.gvx().adf(176);
            float f4 = cux2.gvx().adc(240);
            float f5 = cux2.gvx().adf(240);
            float f6 = f - 50.0f - (1.0f - f3 / f2 + (1.0f - f5 / f4)) / 2.0f * f;
            cux2.gvx().aac(386, f6);
            return;
        }
        float f = (int)cuq.bfm(cux2.gvx().adf(176));
        float f7 = (int)cuq.bfm(cux2.gvx().adf(240));
        if (f > 100.0f) {
            f = (float)((int)f) + (f - 100.0f) / 2.0f;
        }
        float f8 = 0.0f;
        if (cux2.had().bzh(SFSkillConstants.wer)) {
            f8 = 15.0f;
        }
        float f9 = 0.0f;
        if (cux2.had().bzh(SFSkillConstants.wgb)) {
            f9 = 15.0f;
        }
        float f10 = 200.0f + f + f7 + f8 + f9;
        cux2.gvx().aac(386, f10);
    }

    public static void aan(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = 120.0f;
        cux2.gvx().aac(194, f);
    }

    public static void aao(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = cux2.gvx().adf(416);
        aiq aiq2 = cux2.bes();
        if (aiq2 != null && !cux2.hgt() && aiq2.bav() && !aiq2.baw()) {
            f *= 2.0f;
        }
        float f2 = 100.0f;
        float f3 = 1.0f * f * (1.0f + 0.25f * f2 / 100.0f);
        cux2.hao().aar(352, f3);
    }

    public static void aap(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = cux2.gvx().adf(448);
        if (cux2.bes().bav() && !cux2.bes().baw()) {
            f *= 2.0f;
        }
        float f2 = 100.0f;
        float f3 = 2.0f * f * (1.0f + 0.25f * f2 / 100.0f);
        if (cux2.bes().vin() != null) {
            f3 *= 1.0f + cux2.bes().vin().wjf();
        }
        cux2.hao().aar(384, f3);
    }

    public static void aaq(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        if (cux2.hgt()) {
            return;
        }
        float f = cux2.gvx().adf(464);
        if (cux2.bes().bav() && !cux2.bes().baw()) {
            f *= 2.0f;
        }
        float f2 = 1.5f * f * 1.25f;
        cux2.hao().aar(400, f2);
    }

    public static float aar(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return 0.0f;
        }
        if (cux2.hgt()) {
            return 0.0f;
        }
        afu afu2 = cux2.gvx().adb(464);
        if (afu2 == null) {
            return 0.0f;
        }
        float f = afu2.aon();
        return 1.5f * f * 1.25f;
    }

    public static void aas(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        if (cux2.hgt()) {
            return;
        }
        float f = (int)cuq.bfm(cux2.gvx().adf(192));
        float f2 = (int)cuq.bfm(cux2.gvx().adf(224));
        if (f > 100.0f) {
            f = (float)((int)f) + (f - 100.0f) / 2.0f;
        }
        float f3 = 0.0f;
        if (cux2.had().bzh(SFSkillConstants.wge)) {
            f3 = 15.0f;
        }
        float f4 = 0.0f;
        if (cux2.had().bzh(SFSkillConstants.wfb)) {
            f4 = 15.0f;
        }
        float f5 = 200.0f + f + f2 + f3 + f4;
        cux2.gvx().aac(402, f5);
    }

    public static void aat(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = 120.0f;
        cux2.gvx().aac(210, f);
    }

    public static void aau(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = 120.0f;
        cux2.gvx().aac(226, f);
    }

    public static void aav(cux cux2) {
        if (!cuq.aaa(cux2)) {
            return;
        }
        float f = 120.0f;
        cux2.gvx().aac(242, f);
    }
}

