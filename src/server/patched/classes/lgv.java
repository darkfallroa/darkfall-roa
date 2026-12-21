// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;

public class lgv {
    private static final float liJ = 100.0f;
    private static boolean bX = false;
    private static final dux si = hsj.bvG();
    private static final dux ResourceTree = hsj.bvJ();

    private static boolean g(drx drx2) {
        if (drx2 == null) {
            dkh.c((int)5, (String)"SFPlayerFunction", (String)"validateCreatureObject() CreatureObject is null.");
            return false;
        }
        if (drx2.aup() == null) {
            dkh.c((int)5, (String)"SFPlayerFunction", (String)"validateCreatureObject() AttributeManager is null.");
            return false;
        }
        return true;
    }

    private static boolean b(knc knc2) {
        if (knc2 == null) {
            dkh.c((int)5, (String)"SFPlayerFunction", (String)"validatePlayerObject() PlayerObject is null.");
            return false;
        }
        if (knc2.aup() == null) {
            dkh.c((int)5, (String)"SFPlayerFunction", (String)"validatePlayerObject() AttributeManager is null.");
            return false;
        }
        return true;
    }

    public static boolean d(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return false;
        }
        float f = beo2.aty().Gy(arc.aTt);
        if (f == 0.0f) {
            return false;
        }
        float f2 = 0.1f + 0.2f * f / 100.0f;
        boolean bl = lbh.ckg().bw(f2);
        return bl;
    }

    public static float a(dll dll2, float f) {
        if (!lgv.b((knc)dll2)) {
            return f;
        }
        float f2 = dll2.aty().Gy(arc.aQO);
        int n = hhi.hd((float)f2);
        return f *= 1.0f + 0.0625f * (float)n;
    }

    public static float a(beo beo2, int n, float f) {
        float f2;
        if (!lgv.b((knc)beo2)) {
            return 0.0f;
        }
        float f3 = 0.0f;
        if (ResourceTree.isDescendant(n, lft.kZU)) {
            float f4;
            float f5 = beo2.aty().Gy(arc.aTB);
            if (f5 > 0.0f) {
                f3 = 0.5f * f5;
            }
            if ((f4 = beo2.aty().Gy(arc.aTI)) > 0.0f) {
                f3 += (f + f3) * (0.1f * (f4 / 100.0f));
            }
        } else if (ResourceTree.isDescendant(n, lft.kZw) && (f2 = beo2.aty().Gy(arc.aTC)) > 0.0f) {
            f3 = 0.5f * f2;
        }
        return f3;
    }

    public static float b(dll dll2, float f) {
        if (!lgv.b((knc)dll2)) {
            return f;
        }
        float f2 = dll2.aty().Gy(arc.aTz);
        if (f2 > 0.0f) {
            f *= 1.1f + 0.2f * f2 / 100.0f;
        }
        return f;
    }

    public static float a(beo beo2, float f) {
        if (!lgv.b((knc)beo2)) {
            return f;
        }
        float f2 = beo2.aty().Gy(arc.aTb);
        if (f2 > 0.0f) {
            f *= 1.0f - 0.3f * f2 / 100.0f;
        }
        return f;
    }

    public static float a(drx drx2, float f) {
        if (!lgv.g(drx2)) {
            return 0.0f;
        }
        if (f < 0.0f) {
            f *= -1.0f;
        }
        float f2 = drx2.aup().q(384);
        float f3 = f * 0.1f;
        float f4 = 0.0f;
        f4 = f2 >= f3 ? (f3 *= 1.5f) : f2;
        return -f4;
    }

    public static float a(beo beo2, int n) {
        float f;
        if (!lgv.b((knc)beo2)) {
            return 0.0f;
        }
        float f2 = lft.cg((int)n, (int)9856);
        if (f2 == 0.0f) {
            dkh.c((int)5, (String)"SFPlayerFunction", (String)("computeNourishmentDuration() NourishmentDuration is invalid for '" + ResourceTree.getName(n) + "'"));
            f2 = 1.0f;
        }
        float f3 = f2;
        float f4 = beo2.aty().Gy(arc.aTK);
        if (f4 > 0.0f) {
            f3 += f2 * (0.1f + 0.4f * (f4 / 100.0f));
        }
        if ((f = beo2.aty().Gy(arc.aTy)) > 0.0f) {
            f3 += f2 * (0.05f + 0.3f * f / 100.0f);
        }
        return f3;
    }

    public static float b(drx drx2, float f) {
        if (!lgv.g(drx2)) {
            return 0.0f;
        }
        float f2 = 6.0f * izc.r((float)(1.0f - f), (float)0.0f, (float)1.0f);
        float f3 = 0.0f;
        if (drx2.atA().d(SFSkillExtension.ExtensionType.GUARDSMAN)) {
            f3 = f2 * 0.75f;
        }
        float f4 = f2 - f3;
        return f4;
    }

    public static float a(knc knc2, int n) {
        float f;
        float f2;
        if (!lgv.b(knc2)) {
            return 0.0f;
        }
        float f3 = 0.0f;
        if (si.isDescendant(n, mk.ub) && (f2 = knc2.aty().Gy(arc.aTF)) > 0.0f) {
            f = 0.5f + 2.5f * (f2 / 100.0f);
            f3 += f;
        }
        if (si.isDescendant(n, mk.uc) && (f2 = knc2.aty().Gy(arc.aTu)) > 0.0f) {
            f = 0.5f * f2 / 100.0f;
            f3 += f;
        }
        if (si.isDescendant(n, mk.uf) && (f2 = knc2.aty().Gy(arc.aTk)) > 0.0f) {
            f = 0.1f + 0.4f * f2 / 100.0f;
            f3 += f;
        }
        return f3;
    }

    public static float a(knc knc2, float f) {
        if (!lgv.b(knc2)) {
            return f;
        }
        float f2 = knc2.aty().Gy(arc.aQZ);
        int n = hhi.hd((float)f2);
        float f3 = knc2.aty().Gy(arc.aTN);
        int n2 = -1;
        float f4 = f * (1.0f + 0.0125f * (float)n);
        if (f3 > 0.0f) {
            n2 = hhi.hd((float)f3);
            f4 += f * (0.1f + 0.04f * (float)n2);
        }
        return f4;
    }

    public static float k(dll dll2) {
        float f = 100.0f;
        if (!lgv.b((knc)dll2)) {
            return f;
        }
        float f2 = dll2.aty().Gy(arc.aTJ) / 10.0f;
        float f3 = dll2.aty().Gy(arc.aTS) / 10.0f;
        float f4 = 0.0f;
        if (dll2.atA().d(SFSkillExtension.ExtensionType.MASTER_SCOUT)) {
            f4 = 15.0f;
        }
        float f5 = f + f2 + f3 + f4;
        return f5;
    }

    public static void e(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        if (beo2.KB()) {
            return;
        }
        float f = (int)beo2.aty().Gy(arc.aTe);
        float f2 = (int)(beo2.aup().q(192) / 2.0f);
        float f3 = (int)(beo2.aup().q(224) / 2.0f);
        float f4 = 100.0f + f + f2 + f3;
        beo2.aup().l(1506, f4);
    }

    public static void f(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aty().Gy(arc.aTp) / 10.0f;
        float f2 = 100.0f + f;
        beo2.aup().l(162, f2);
    }

    public static void g(beo beo2) {
        float f;
        float f2;
        float f3;
        if (!lgv.b((knc)beo2)) {
            return;
        }
        if (beo2.KB()) {
            float f4;
            float f5 = beo2.aup().pt(352);
            float f6 = beo2.aup().q(354);
            float f7 = beo2.aup().pt(208);
            float f8 = beo2.aup().q(208);
            float f9 = beo2.aup().pt(224);
            float f10 = beo2.aup().q(224);
            bka bka2 = beo2.aup().pw(208);
            bka bka3 = beo2.aup().pw(224);
            float f11 = bka2.abn();
            float f12 = bka3.abn();
            float f13 = (f6 + beo2.aup().lFI) / (f11 + f12);
            float f14 = f5 / (f7 + f9);
            float f15 = f13 / f14;
            float f16 = (f8 + f10) * (f15 * (f5 / (f7 + f9)));
            beo2.aup().lFI += f6 - f16;
            if (f16 < f6 && f16 < f6 - (f4 = f6 / 10.0f)) {
                f16 = f6 - f4;
            }
            beo2.aup().l(354, f16);
            f4 = beo2.aup().q(352);
            if (f6 < f16) {
                float f17 = f6 - f4;
                beo2.aup().l(352, f16 - f17);
            }
            return;
        }
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        float f23 = 0.0f;
        float f24 = beo2.aup().q(208);
        float f25 = beo2.aup().ps(208);
        float f26 = beo2.aup().pt(208);
        if (f24 > f25 && f26 > f25) {
            f3 = (f24 - f25) / (f26 - f25);
            izc.r((float)f3, (float)0.0f, (float)1.0f);
            f18 = (int)izc.lerp((float)(f25 / 2.0f), (float)(f26 / 2.0f), (float)f3);
        } else {
            f2 = f24 / f25;
            izc.r((float)f2, (float)0.0f, (float)1.0f);
            f18 = (int)(f24 / (1.0f + f2));
        }
        f3 = beo2.aup().q(224);
        float f27 = beo2.aup().ps(224);
        float f28 = beo2.aup().pt(224);
        if (f3 > f27 && f28 > f27) {
            f = (f3 - f27) / (f28 - f27);
            izc.r((float)f, (float)0.0f, (float)1.0f);
            f19 = (int)izc.lerp((float)(f27 * 2.0f), (float)(f28 * 2.0f), (float)f);
        } else {
            f2 = f3 / f27;
            izc.r((float)f2, (float)0.0f, (float)1.0f);
            f19 = (int)(f3 * (2.0f + (1.0f - f2) * 2.0f));
        }
        f = beo2.aty().Gy(arc.aTA);
        f2 = f / 100.0f;
        izc.r((float)(f2 *= 9.0f), (float)0.0f, (float)9.0f);
        f23 = Math.round(f / (1.0f + f2));
        f20 = (int)(beo2.aty().Gy(arc.aTH) / 20.0f);
        f21 = (int)(beo2.aty().Gy(arc.aTm) / 20.0f);
        f22 = (int)(beo2.aty().Gy(arc.aTq) / 20.0f);
        float f29 = 150.0f + f18 + f19 + f20 + f21 + f22 + f23;
        beo2.aup().l(354, f29);
    }

    public static void h(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aty().Gy(arc.aTd) / 10.0f;
        float f2 = 100.0f + f;
        beo2.aup().l(178, f2);
    }

    public static void i(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = (int)beo2.aty().Gy(arc.aTr);
        float f2 = gsr.hEo + f;
        beo2.eR().rK().in(f2);
    }

    public static void j(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        if (beo2.KB()) {
            float f = beo2.aup().pt(384);
            float f2 = beo2.aup().ps(176);
            float f3 = beo2.aup().q(176);
            float f4 = beo2.aup().ps(240);
            float f5 = beo2.aup().q(240);
            float f6 = f - 50.0f - (1.0f - f3 / f2 + (1.0f - f5 / f4)) / 2.0f * f;
            beo2.aup().l(386, f6);
            return;
        }
        float f = (int)(beo2.aup().q(176) * 2.0f);
        float f7 = (int)beo2.aup().q(240);
        float f8 = (int)(beo2.aty().Gy(arc.aTc) / 10.0f);
        float f9 = (int)(beo2.aty().Gy(arc.aTg) / 10.0f);
        float f10 = (int)(beo2.aty().Gy(arc.aTL) / 10.0f);
        float f11 = (int)(beo2.aty().Gy(arc.aTO) / 10.0f);
        float f12 = 100.0f + f + f7 + f8 + f9 + f10 + f11;
        beo2.aup().l(386, f12);
    }

    public static void k(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aty().Gy(arc.aTi) / 10.0f;
        float f2 = 100.0f + f;
        beo2.aup().l(194, f2);
    }

    public static void l(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aup().q(416);
        float f2 = beo2.aty().Gy(arc.aTh);
        float f3 = 1.0f * f * (1.0f + 0.25f * f2 / 100.0f);
        beo2.yf().g(352, DfRoa64Food.passiveRate((float)f3, (beo)beo2, (int)352));
    }

    public static void m(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aup().q(448);
        float f2 = beo2.aty().Gy(arc.aTj);
        float f3 = 2.0f * f * (1.0f + 0.25f * f2 / 100.0f);
        beo2.yf().g(384, DfRoa64Food.passiveRate((float)f3, (beo)beo2, (int)384));
    }

    public static void n(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        if (beo2.KB()) {
            return;
        }
        float f = beo2.aup().q(464);
        float f2 = beo2.aty().Gy(arc.aTf);
        float f3 = 1.5f * f * (1.0f + 0.25f * f2 / 100.0f);
        beo2.yf().g(400, DfRoa64Food.passiveRate((float)f3, (beo)beo2, (int)400));
    }

    public static void o(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        if (beo2.KB()) {
            return;
        }
        float f = (int)beo2.aup().q(192);
        float f2 = (int)beo2.aup().q(224);
        float f3 = (int)(beo2.aty().Gy(arc.aTs) / 10.0f);
        float f4 = 200.0f + f + f2 + f3;
        beo2.aup().l(402, f4);
    }

    public static void p(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aty().Gy(arc.aTo) / 10.0f;
        float f2 = 100.0f + f;
        beo2.aup().l(210, f2);
    }

    public static void q(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aty().Gy(arc.aTx) / 10.0f;
        float f2 = 100.0f + f;
        beo2.aup().l(226, f2);
    }

    public static void r(beo beo2) {
        if (!lgv.b((knc)beo2)) {
            return;
        }
        float f = beo2.aty().Gy(arc.aTl) / 10.0f;
        float f2 = 100.0f + f;
        beo2.aup().l(242, f2);
    }
}

