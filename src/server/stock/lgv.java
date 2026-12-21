// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class lgv {
    private static final float liJ = 100.0f;
    private static boolean bX = false;
    private static final dux si = hsj.bvG();
    private static final dux ResourceTree = hsj.bvJ();

    private static boolean g(drx drx2) {
        if (drx2 == null) {
            dkh.c(5, "SFPlayerFunction", "validateCreatureObject() CreatureObject is null.");
            return false;
        }
        if (drx2.aup() == null) {
            dkh.c(5, "SFPlayerFunction", "validateCreatureObject() AttributeManager is null.");
            return false;
        }
        return true;
    }

    private static boolean b(knc knc2) {
        if (knc2 == null) {
            dkh.c(5, "SFPlayerFunction", "validatePlayerObject() PlayerObject is null.");
            return false;
        }
        if (knc2.aup() == null) {
            dkh.c(5, "SFPlayerFunction", "validatePlayerObject() AttributeManager is null.");
            return false;
        }
        return true;
    }

    public static boolean d(beo beo2) {
        if (!lgv.b(beo2)) {
            return false;
        }
        float f2 = beo2.aty().Gy(arc.aTt);
        if (f2 == 0.0f) {
            return false;
        }
        float f3 = 0.1f + 0.2f * f2 / 100.0f;
        boolean bl2 = lbh.ckg().bw(f3);
        return bl2;
    }

    public static float a(dll dll2, float f2) {
        if (!lgv.b(dll2)) {
            return f2;
        }
        float f3 = dll2.aty().Gy(arc.aQO);
        int n2 = hhi.hd(f3);
        return f2 *= 1.0f + 0.0625f * (float)n2;
    }

    public static float a(beo beo2, int n2, float f2) {
        float f3;
        if (!lgv.b(beo2)) {
            return 0.0f;
        }
        float f4 = 0.0f;
        if (ResourceTree.isDescendant(n2, lft.kZU)) {
            float f5;
            float f6 = beo2.aty().Gy(arc.aTB);
            if (f6 > 0.0f) {
                f4 = 0.5f * f6;
            }
            if ((f5 = beo2.aty().Gy(arc.aTI)) > 0.0f) {
                f4 += (f2 + f4) * (0.1f * (f5 / 100.0f));
            }
        } else if (ResourceTree.isDescendant(n2, lft.kZw) && (f3 = beo2.aty().Gy(arc.aTC)) > 0.0f) {
            f4 = 0.5f * f3;
        }
        return f4;
    }

    public static float b(dll dll2, float f2) {
        if (!lgv.b(dll2)) {
            return f2;
        }
        float f3 = dll2.aty().Gy(arc.aTz);
        if (f3 > 0.0f) {
            f2 *= 1.1f + 0.2f * f3 / 100.0f;
        }
        return f2;
    }

    public static float a(beo beo2, float f2) {
        if (!lgv.b(beo2)) {
            return f2;
        }
        float f3 = beo2.aty().Gy(arc.aTb);
        if (f3 > 0.0f) {
            f2 *= 1.0f - 0.3f * f3 / 100.0f;
        }
        return f2;
    }

    public static float a(drx drx2, float f2) {
        if (!lgv.g(drx2)) {
            return 0.0f;
        }
        if (f2 < 0.0f) {
            f2 *= -1.0f;
        }
        float f3 = drx2.aup().q(384);
        float f4 = f2 * 0.1f;
        float f5 = 0.0f;
        f5 = f3 >= f4 ? (f4 *= 1.5f) : f3;
        return -f5;
    }

    public static float a(beo beo2, int n2) {
        float f2;
        if (!lgv.b(beo2)) {
            return 0.0f;
        }
        float f3 = lft.cg(n2, 9856);
        if (f3 == 0.0f) {
            dkh.c(5, "SFPlayerFunction", "computeNourishmentDuration() NourishmentDuration is invalid for '" + ResourceTree.getName(n2) + "'");
            f3 = 1.0f;
        }
        float f4 = f3;
        float f5 = beo2.aty().Gy(arc.aTK);
        if (f5 > 0.0f) {
            f4 += f3 * (0.1f + 0.4f * (f5 / 100.0f));
        }
        if ((f2 = beo2.aty().Gy(arc.aTy)) > 0.0f) {
            f4 += f3 * (0.05f + 0.3f * f2 / 100.0f);
        }
        return f4;
    }

    public static float b(drx drx2, float f2) {
        if (!lgv.g(drx2)) {
            return 0.0f;
        }
        float f3 = 6.0f * izc.r(1.0f - f2, 0.0f, 1.0f);
        float f4 = 0.0f;
        if (drx2.atA().d(SFSkillExtension$ExtensionType.GUARDSMAN)) {
            f4 = f3 * 0.75f;
        }
        float f5 = f3 - f4;
        return f5;
    }

    public static float a(knc knc2, int n2) {
        float f2;
        float f3;
        if (!lgv.b(knc2)) {
            return 0.0f;
        }
        float f4 = 0.0f;
        if (si.isDescendant(n2, mk.ub) && (f3 = knc2.aty().Gy(arc.aTF)) > 0.0f) {
            f2 = 0.5f + 2.5f * (f3 / 100.0f);
            f4 += f2;
        }
        if (si.isDescendant(n2, mk.uc) && (f3 = knc2.aty().Gy(arc.aTu)) > 0.0f) {
            f2 = 0.5f * f3 / 100.0f;
            f4 += f2;
        }
        if (si.isDescendant(n2, mk.uf) && (f3 = knc2.aty().Gy(arc.aTk)) > 0.0f) {
            f2 = 0.1f + 0.4f * f3 / 100.0f;
            f4 += f2;
        }
        return f4;
    }

    public static float a(knc knc2, float f2) {
        if (!lgv.b(knc2)) {
            return f2;
        }
        float f3 = knc2.aty().Gy(arc.aQZ);
        int n2 = hhi.hd(f3);
        float f4 = knc2.aty().Gy(arc.aTN);
        int n3 = -1;
        float f5 = f2 * (1.0f + 0.0125f * (float)n2);
        if (f4 > 0.0f) {
            n3 = hhi.hd(f4);
            f5 += f2 * (0.1f + 0.04f * (float)n3);
        }
        return f5;
    }

    public static float k(dll dll2) {
        float f2 = 100.0f;
        if (!lgv.b(dll2)) {
            return f2;
        }
        float f3 = dll2.aty().Gy(arc.aTJ) / 10.0f;
        float f4 = dll2.aty().Gy(arc.aTS) / 10.0f;
        float f5 = 0.0f;
        if (dll2.atA().d(SFSkillExtension$ExtensionType.MASTER_SCOUT)) {
            f5 = 15.0f;
        }
        float f6 = f2 + f3 + f4 + f5;
        return f6;
    }

    public static void e(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        if (beo2.KB()) {
            return;
        }
        float f2 = (int)beo2.aty().Gy(arc.aTe);
        float f3 = (int)(beo2.aup().q(192) / 2.0f);
        float f4 = (int)(beo2.aup().q(224) / 2.0f);
        float f5 = 100.0f + f2 + f3 + f4;
        beo2.aup().l(1506, f5);
    }

    public static void f(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aty().Gy(arc.aTp) / 10.0f;
        float f3 = 100.0f + f2;
        beo2.aup().l(162, f3);
    }

    public static void g(beo beo2) {
        float f2;
        float f3;
        float f4;
        if (!lgv.b(beo2)) {
            return;
        }
        if (beo2.KB()) {
            float f5;
            float f6 = beo2.aup().pt(352);
            float f7 = beo2.aup().q(354);
            float f8 = beo2.aup().pt(208);
            float f9 = beo2.aup().q(208);
            float f10 = beo2.aup().pt(224);
            float f11 = beo2.aup().q(224);
            bka bka2 = beo2.aup().pw(208);
            bka bka3 = beo2.aup().pw(224);
            float f12 = bka2.abn();
            float f13 = bka3.abn();
            float f14 = (f7 + beo2.aup().lFI) / (f12 + f13);
            float f15 = f6 / (f8 + f10);
            float f16 = f14 / f15;
            float f17 = (f9 + f11) * (f16 * (f6 / (f8 + f10)));
            beo2.aup().lFI += f7 - f17;
            if (f17 < f7 && f17 < f7 - (f5 = f7 / 10.0f)) {
                f17 = f7 - f5;
            }
            beo2.aup().l(354, f17);
            f5 = beo2.aup().q(352);
            if (f7 < f17) {
                float f18 = f7 - f5;
                beo2.aup().l(352, f17 - f18);
            }
            return;
        }
        float f19 = 0.0f;
        float f20 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        float f23 = 0.0f;
        float f24 = 0.0f;
        float f25 = beo2.aup().q(208);
        float f26 = beo2.aup().ps(208);
        float f27 = beo2.aup().pt(208);
        if (f25 > f26 && f27 > f26) {
            f4 = (f25 - f26) / (f27 - f26);
            izc.r(f4, 0.0f, 1.0f);
            f19 = (int)izc.lerp(f26 / 2.0f, f27 / 2.0f, f4);
        } else {
            f3 = f25 / f26;
            izc.r(f3, 0.0f, 1.0f);
            f19 = (int)(f25 / (1.0f + f3));
        }
        f4 = beo2.aup().q(224);
        float f28 = beo2.aup().ps(224);
        float f29 = beo2.aup().pt(224);
        if (f4 > f28 && f29 > f28) {
            f2 = (f4 - f28) / (f29 - f28);
            izc.r(f2, 0.0f, 1.0f);
            f20 = (int)izc.lerp(f28 * 2.0f, f29 * 2.0f, f2);
        } else {
            f3 = f4 / f28;
            izc.r(f3, 0.0f, 1.0f);
            f20 = (int)(f4 * (2.0f + (1.0f - f3) * 2.0f));
        }
        f2 = beo2.aty().Gy(arc.aTA);
        f3 = f2 / 100.0f;
        izc.r(f3 *= 9.0f, 0.0f, 9.0f);
        f24 = Math.round(f2 / (1.0f + f3));
        f21 = (int)(beo2.aty().Gy(arc.aTH) / 20.0f);
        f22 = (int)(beo2.aty().Gy(arc.aTm) / 20.0f);
        f23 = (int)(beo2.aty().Gy(arc.aTq) / 20.0f);
        float f30 = 150.0f + f19 + f20 + f21 + f22 + f23 + f24;
        beo2.aup().l(354, f30);
    }

    public static void h(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aty().Gy(arc.aTd) / 10.0f;
        float f3 = 100.0f + f2;
        beo2.aup().l(178, f3);
    }

    public static void i(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = (int)beo2.aty().Gy(arc.aTr);
        float f3 = gsr.hEo + f2;
        beo2.eR().rK().in(f3);
    }

    public static void j(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        if (beo2.KB()) {
            float f2 = beo2.aup().pt(384);
            float f3 = beo2.aup().ps(176);
            float f4 = beo2.aup().q(176);
            float f5 = beo2.aup().ps(240);
            float f6 = beo2.aup().q(240);
            float f7 = f2 - 50.0f - (1.0f - f4 / f3 + (1.0f - f6 / f5)) / 2.0f * f2;
            beo2.aup().l(386, f7);
            return;
        }
        float f8 = (int)(beo2.aup().q(176) * 2.0f);
        float f9 = (int)beo2.aup().q(240);
        float f10 = (int)(beo2.aty().Gy(arc.aTc) / 10.0f);
        float f11 = (int)(beo2.aty().Gy(arc.aTg) / 10.0f);
        float f12 = (int)(beo2.aty().Gy(arc.aTL) / 10.0f);
        float f13 = (int)(beo2.aty().Gy(arc.aTO) / 10.0f);
        float f14 = 100.0f + f8 + f9 + f10 + f11 + f12 + f13;
        beo2.aup().l(386, f14);
    }

    public static void k(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aty().Gy(arc.aTi) / 10.0f;
        float f3 = 100.0f + f2;
        beo2.aup().l(194, f3);
    }

    public static void l(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aup().q(416);
        float f3 = beo2.aty().Gy(arc.aTh);
        float f4 = 1.0f * f2 * (1.0f + 0.25f * f3 / 100.0f);
        beo2.yf().g(352, f4);
    }

    public static void m(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aup().q(448);
        float f3 = beo2.aty().Gy(arc.aTj);
        float f4 = 2.0f * f2 * (1.0f + 0.25f * f3 / 100.0f);
        beo2.yf().g(384, f4);
    }

    public static void n(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        if (beo2.KB()) {
            return;
        }
        float f2 = beo2.aup().q(464);
        float f3 = beo2.aty().Gy(arc.aTf);
        float f4 = 1.5f * f2 * (1.0f + 0.25f * f3 / 100.0f);
        beo2.yf().g(400, f4);
    }

    public static void o(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        if (beo2.KB()) {
            return;
        }
        float f2 = (int)beo2.aup().q(192);
        float f3 = (int)beo2.aup().q(224);
        float f4 = (int)(beo2.aty().Gy(arc.aTs) / 10.0f);
        float f5 = 200.0f + f2 + f3 + f4;
        beo2.aup().l(402, f5);
    }

    public static void p(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aty().Gy(arc.aTo) / 10.0f;
        float f3 = 100.0f + f2;
        beo2.aup().l(210, f3);
    }

    public static void q(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aty().Gy(arc.aTx) / 10.0f;
        float f3 = 100.0f + f2;
        beo2.aup().l(226, f3);
    }

    public static void r(beo beo2) {
        if (!lgv.b(beo2)) {
            return;
        }
        float f2 = beo2.aty().Gy(arc.aTl) / 10.0f;
        float f3 = 100.0f + f2;
        beo2.aup().l(242, f3);
    }
}

