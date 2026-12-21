// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.proxy.Roa64HarvestTiming;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;

public class djw {
    private static dux ResourceTree = hsj.bvJ();
    private static dux Xl = hsj.bvK();

    private djw() {
    }

    public static float b(kor kor2, int n) {
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"computeSkillFunction() Skill is null.");
            return 0.0f;
        }
        if (!djw.bb(kor2)) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"computeSkillFunction() Skill is not properly initialized.");
            return 0.0f;
        }
        int n2 = kor2.gQ();
        dkh.c((int)5, (String)"SFSkillFunction", (String)("computeSkillFunction() Could not find skillfunction '" + dzg.nv((int)n) + "' for skill '" + Xl.getName(n2) + "'"));
        return 0.0f;
    }

    public static float c(kor kor2, int n) {
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"computeGeneralSkillFunction() Skill is null.");
            return 0.0f;
        }
        if (!djw.bb(kor2)) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"computeGeneralSkillFunction() Skill is not properly initialized.");
            return 0.0f;
        }
        switch (n) {
            case 257: {
                return djw.b(kor2);
            }
            case 258: {
                return djw.c(kor2);
            }
            case 259: {
                return djw.d(kor2);
            }
            case 260: {
                return djw.e(kor2);
            }
            case 261: {
                return djw.f(kor2);
            }
            case 262: {
                return djw.g(kor2);
            }
            case 263: {
                return djw.h(kor2);
            }
            case 264: {
                return djw.i(kor2);
            }
            case 265: {
                return djw.j(kor2);
            }
            case 266: {
                return djw.k(kor2);
            }
            case 267: {
                return djw.l(kor2);
            }
            case 268: {
                return djw.m(kor2);
            }
            case 269: {
                return djw.n(kor2);
            }
            case 270: {
                return djw.o(kor2);
            }
            case 271: {
                return djw.p(kor2);
            }
            case 272: {
                return djw.q(kor2);
            }
            case 273: {
                return djw.r(kor2);
            }
            case 513: {
                return djw.s(kor2);
            }
            case 514: {
                return djw.t(kor2);
            }
            case 515: {
                return djw.u(kor2);
            }
            case 516: {
                return djw.v(kor2);
            }
            case 517: {
                return djw.w(kor2);
            }
            case 518: {
                return djw.x(kor2);
            }
            case 519: {
                return djw.y(kor2);
            }
            case 520: {
                return djw.z(kor2);
            }
            case 521: {
                return djw.A(kor2);
            }
            case 522: {
                return djw.B(kor2);
            }
            case 523: {
                return djw.C(kor2);
            }
            case 524: {
                return djw.D(kor2);
            }
            case 525: {
                return djw.E(kor2);
            }
            case 526: {
                return djw.F(kor2);
            }
            case 769: {
                return djw.G(kor2);
            }
            case 770: {
                return djw.H(kor2);
            }
            case 771: {
                return djw.I(kor2);
            }
            case 772: {
                return djw.J(kor2);
            }
            case 773: {
                return djw.K(kor2);
            }
            case 774: {
                return djw.L(kor2);
            }
            case 775: {
                return djw.M(kor2);
            }
            case 1025: {
                return djw.N(kor2);
            }
            case 1026: {
                return djw.O(kor2);
            }
            case 1027: {
                return djw.P(kor2);
            }
            case 1028: {
                return djw.Q(kor2);
            }
            case 1029: {
                return djw.R(kor2);
            }
            case 1030: {
                return djw.S(kor2);
            }
            case 1031: {
                return djw.T(kor2);
            }
            case 1032: {
                return djw.U(kor2);
            }
            case 1033: {
                return djw.V(kor2);
            }
            case 1034: {
                return djw.W(kor2);
            }
            case 1035: {
                return djw.X(kor2);
            }
            case 1036: {
                return djw.Y(kor2);
            }
            case 1037: {
                return djw.Z(kor2);
            }
            case 1038: {
                return djw.aa(kor2);
            }
            case 1281: {
                return djw.ab(kor2);
            }
            case 1282: {
                return djw.ac(kor2);
            }
            case 1283: {
                return djw.ad(kor2);
            }
            case 1284: {
                return djw.ae(kor2);
            }
            case 1285: {
                return djw.af(kor2);
            }
            case 1286: {
                return djw.ag(kor2);
            }
            case 1287: {
                return djw.ah(kor2);
            }
            case 1288: {
                return djw.ai(kor2);
            }
            case 1289: {
                return djw.aj(kor2);
            }
            case 1290: {
                return djw.ak(kor2);
            }
            case 1291: {
                return djw.al(kor2);
            }
            case 1292: {
                return djw.am(kor2);
            }
            case 1293: {
                return djw.an(kor2);
            }
            case 1294: {
                return djw.ao(kor2);
            }
            case 1295: {
                return djw.ap(kor2);
            }
            case 1296: {
                return djw.aq(kor2);
            }
            case 1297: {
                return djw.ar(kor2);
            }
            case 1298: {
                return djw.as(kor2);
            }
            case 1537: {
                return djw.at(kor2);
            }
            case 1538: {
                return djw.au(kor2);
            }
            case 1539: {
                return djw.av(kor2);
            }
            case 1540: {
                return djw.aw(kor2);
            }
            case 1541: {
                return djw.ax(kor2);
            }
            case 1542: {
                return djw.ay(kor2);
            }
            case 1543: {
                return djw.az(kor2);
            }
            case 1544: {
                return djw.aA(kor2);
            }
            case 1545: {
                return djw.aB(kor2);
            }
            case 1546: {
                return djw.aC(kor2);
            }
            case 1793: {
                return djw.aD(kor2);
            }
            case 1794: {
                return djw.aE(kor2);
            }
            case 1795: {
                return djw.aF(kor2);
            }
            case 1796: {
                return djw.aG(kor2);
            }
            case 1797: {
                return djw.aH(kor2);
            }
            case 2049: {
                return djw.aI(kor2);
            }
            case 2050: {
                return djw.aJ(kor2);
            }
            case 2051: {
                return djw.aK(kor2);
            }
            case 2052: {
                return djw.aL(kor2);
            }
            case 2053: {
                return djw.aM(kor2);
            }
            case 2054: {
                return djw.aN(kor2);
            }
            case 2055: {
                return djw.aO(kor2);
            }
            case 2056: {
                return djw.aP(kor2);
            }
            case 2057: {
                return djw.aQ(kor2);
            }
            case 2058: {
                return djw.aR(kor2);
            }
            case 2059: {
                return djw.aS(kor2);
            }
            case 2060: {
                return djw.aT(kor2);
            }
            case 2061: {
                return djw.aU(kor2);
            }
            case 2062: {
                return djw.aV(kor2);
            }
            case 2063: {
                return djw.aW(kor2);
            }
            case 2064: {
                return djw.aX(kor2);
            }
            case 2065: {
                return djw.aY(kor2);
            }
            case 2066: {
                return djw.aZ(kor2);
            }
            case 2067: {
                return djw.ba(kor2);
            }
            case 2068: {
                return djw.bs(kor2);
            }
            case 2070: {
                return djw.bt(kor2);
            }
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("computeGeneralSkillFunction() Could not find general skillfunction '" + dzg.nv((int)n) + "'"));
        return 0.0f;
    }

    public static float a(kor kor2, int n, aax aax2) {
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"computeAlternativeCraftingSkillFunction() Skill is null.");
            return 0.0f;
        }
        if (!djw.bb(kor2)) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"computeAlternativeCraftingSkillFunction() Skill is not properly initialized.");
            return 0.0f;
        }
        if (aax2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"computeAlternativeCraftingSkillFunction() Recipe is null.");
            return 0.0f;
        }
        switch (n) {
            case 1537: {
                return djw.c(kor2, aax2);
            }
            case 1538: {
                return djw.d(kor2, aax2);
            }
            case 1539: {
                return djw.e(kor2, aax2);
            }
            case 1540: {
                return djw.f(kor2, aax2);
            }
            case 1541: {
                return djw.g(kor2, aax2);
            }
            case 1542: {
                return djw.h(kor2, aax2);
            }
            case 1543: {
                return djw.i(kor2, aax2);
            }
            case 1544: {
                return djw.j(kor2, aax2);
            }
            case 1545: {
                return djw.a(kor2, aax2);
            }
            case 1546: {
                return djw.b(kor2, aax2);
            }
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("computeAlternativeCraftingSkillFunction() Could not find alternative crafting skillfunction '" + dzg.nv((int)n) + "'"));
        return 0.0f;
    }

    public static boolean am(int n, int n2) {
        switch (n) {
            case 0: {
                switch (n2) {
                    case 257: {
                        return true;
                    }
                    case 258: {
                        return true;
                    }
                    case 259: {
                        return true;
                    }
                    case 260: {
                        return true;
                    }
                    case 261: {
                        return true;
                    }
                    case 262: {
                        return true;
                    }
                    case 263: {
                        return true;
                    }
                    case 264: {
                        return true;
                    }
                    case 265: {
                        return true;
                    }
                    case 266: {
                        return true;
                    }
                    case 267: {
                        return true;
                    }
                    case 268: {
                        return true;
                    }
                    case 269: {
                        return true;
                    }
                    case 270: {
                        return true;
                    }
                    case 271: {
                        return true;
                    }
                    case 272: {
                        return true;
                    }
                    case 273: {
                        return true;
                    }
                    case 513: {
                        return true;
                    }
                    case 514: {
                        return true;
                    }
                    case 515: {
                        return true;
                    }
                    case 516: {
                        return true;
                    }
                    case 517: {
                        return true;
                    }
                    case 518: {
                        return true;
                    }
                    case 519: {
                        return true;
                    }
                    case 520: {
                        return true;
                    }
                    case 521: {
                        return true;
                    }
                    case 522: {
                        return true;
                    }
                    case 523: {
                        return true;
                    }
                    case 524: {
                        return true;
                    }
                    case 525: {
                        return true;
                    }
                    case 526: {
                        return true;
                    }
                    case 769: {
                        return true;
                    }
                    case 770: {
                        return true;
                    }
                    case 771: {
                        return true;
                    }
                    case 772: {
                        return true;
                    }
                    case 773: {
                        return true;
                    }
                    case 774: {
                        return true;
                    }
                    case 775: {
                        return true;
                    }
                    case 1025: {
                        return true;
                    }
                    case 1026: {
                        return true;
                    }
                    case 1027: {
                        return true;
                    }
                    case 1028: {
                        return true;
                    }
                    case 1029: {
                        return true;
                    }
                    case 1030: {
                        return true;
                    }
                    case 1031: {
                        return true;
                    }
                    case 1032: {
                        return true;
                    }
                    case 1033: {
                        return true;
                    }
                    case 1034: {
                        return true;
                    }
                    case 1035: {
                        return true;
                    }
                    case 1036: {
                        return true;
                    }
                    case 1037: {
                        return true;
                    }
                    case 1038: {
                        return true;
                    }
                    case 1281: {
                        return true;
                    }
                    case 1282: {
                        return true;
                    }
                    case 1283: {
                        return true;
                    }
                    case 1284: {
                        return true;
                    }
                    case 1285: {
                        return true;
                    }
                    case 1286: {
                        return true;
                    }
                    case 1287: {
                        return true;
                    }
                    case 1288: {
                        return true;
                    }
                    case 1289: {
                        return true;
                    }
                    case 1290: {
                        return true;
                    }
                    case 1291: {
                        return true;
                    }
                    case 1292: {
                        return true;
                    }
                    case 1293: {
                        return true;
                    }
                    case 1294: {
                        return true;
                    }
                    case 1295: {
                        return true;
                    }
                    case 1296: {
                        return true;
                    }
                    case 1297: {
                        return true;
                    }
                    case 1298: {
                        return true;
                    }
                    case 1537: {
                        return true;
                    }
                    case 1538: {
                        return true;
                    }
                    case 1539: {
                        return true;
                    }
                    case 1540: {
                        return true;
                    }
                    case 1541: {
                        return true;
                    }
                    case 1542: {
                        return true;
                    }
                    case 1543: {
                        return true;
                    }
                    case 1544: {
                        return true;
                    }
                    case 1545: {
                        return true;
                    }
                    case 1546: {
                        return true;
                    }
                    case 1793: {
                        return true;
                    }
                    case 1794: {
                        return true;
                    }
                    case 1795: {
                        return true;
                    }
                    case 1796: {
                        return true;
                    }
                    case 1797: {
                        return true;
                    }
                    case 2049: {
                        return true;
                    }
                    case 2050: {
                        return true;
                    }
                    case 2051: {
                        return true;
                    }
                    case 2052: {
                        return true;
                    }
                    case 2053: {
                        return true;
                    }
                    case 2054: {
                        return true;
                    }
                    case 2055: {
                        return true;
                    }
                    case 2056: {
                        return true;
                    }
                    case 2057: {
                        return true;
                    }
                    case 2058: {
                        return true;
                    }
                    case 2059: {
                        return true;
                    }
                    case 2060: {
                        return true;
                    }
                    case 2061: {
                        return true;
                    }
                    case 2062: {
                        return true;
                    }
                    case 2063: {
                        return true;
                    }
                    case 2064: {
                        return true;
                    }
                    case 2065: {
                        return true;
                    }
                    case 2066: {
                        return true;
                    }
                    case 2067: {
                        return true;
                    }
                    case 2068: {
                        return true;
                    }
                    case 2070: {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean an(int n, int n2) {
        switch (n) {
            case 0: {
                switch (n2) {
                    case 1537: {
                        return true;
                    }
                    case 1538: {
                        return true;
                    }
                    case 1539: {
                        return true;
                    }
                    case 1540: {
                        return true;
                    }
                    case 1541: {
                        return true;
                    }
                    case 1542: {
                        return true;
                    }
                    case 1543: {
                        return true;
                    }
                    case 1544: {
                        return true;
                    }
                    case 1545: {
                        return true;
                    }
                    case 1546: {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static float b(kor kor2) {
        float f = -2.0f;
        return f;
    }

    private static float c(kor kor2) {
        float f = -3.0f;
        return f;
    }

    private static float d(kor kor2) {
        float f = 16.0f;
        return f;
    }

    private static float e(kor kor2) {
        float f = 4.0f;
        return f;
    }

    private static float f(kor kor2) {
        float f = 2.0f;
        return f;
    }

    private static float g(kor kor2) {
        float f = 8.0f;
        return f;
    }

    private static float h(kor kor2) {
        float f = 3.0f;
        return DfFireballForce.adjust(f, kor2);
    }

    private static float i(kor kor2) {
        float f = -3.0f;
        return f;
    }

    private static float j(kor kor2) {
        float f = 2.0f;
        return f;
    }

    private static float k(kor kor2) {
        float f = -2.0f;
        return f;
    }

    private static float l(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float m(kor kor2) {
        float f = -1.0f;
        return f;
    }

    private static float n(kor kor2) {
        float f = 0.5f;
        return f;
    }

    private static float o(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float p(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float q(kor kor2) {
        float f = 3.0f;
        return f;
    }

    private static float r(kor kor2) {
        float f = 6.0f;
        return f;
    }

    private static float s(kor kor2) {
        float f = djw.e(kor2, 656);
        float f2 = kor2.D(14);
        float f3 = 10.0f * f + f2;
        return f3;
    }

    private static float t(kor kor2) {
        float f = djw.e(kor2, 640);
        float f2 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER);
        float f3 = kor2.aty().bWI().aup().q(208);
        float f4 = arc.fp(1);
        float f5 = arc.fp(1);
        float f6 = djw.c(kor2, SFSkillConstants.RelationTypes.DEFAULT_WEAPON_SKILL);
        kor2.aty();
        float f7 = 100.0f;
        float f8 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f9 = f7 - f8 + 50.0f;
        float f10 = djw.b(0.0f, f9, djw.oa(514));
        float f11 = kor2.D(9);
        float f12 = kor2.cdw();
        float f13 = kor2.D(16);
        float f14 = djw.c(kor2, SFSkillConstants.RelationTypes.MASTERY_SKILL);
        float f15 = djw.e(kor2, 640);
        float f16 = hhi.hd((float)kor2.cdw());
        float f17 = f16 - 3.0f;
        float f18 = djw.a(0.0f, f17, djw.oa(514));
        float f19 = djw.d(kor2, 494384980);
        float f20 = djw.e(kor2, 640);
        float f21 = kor2.aty().Gx(494384980);
        float f22 = f19 * (f20 - 0.46f) * (2.0f + 4.0f * f21 / 100.0f);
        float f23 = djw.a(kor2, 233737189, f22, djw.oa(514));
        float f24 = 38.9f * (f + f2) + 6.0f * (f3 - f4) / (100.0f - f5) + 6.0f * (f6 / 100.0f) + 0.75f * f10 / 10.0f + f11 + f12 * f13 / 100.0f + 5.0f * f14 * f15 / 100.0f + 10.0f * f18 + f23 - 6.6f;
        return f24;
    }

    private static float u(kor kor2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(208);
        float f3 = 0.3f * f + 0.2f * f2;
        return f3;
    }

    private static float v(kor kor2) {
        float f = kor2.D(2);
        float f2 = kor2.aty().bWI().aup().q(6000);
        float f3 = djw.a(kor2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, djw.oa(516));
        float f4 = f * (1.0f + f2) * f3;
        return f4;
    }

    private static float w(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float x(kor kor2) {
        float f = kor2.D(13);
        float f2 = kor2.aty().bWI().aup().q(512);
        float f3 = 2.5f * f * (1.0f + f2);
        return f3;
    }

    private static float y(kor kor2) {
        float f = djw.e(kor2, 688);
        float f2 = kor2.D(17);
        float f3 = 0.25f * f + f2;
        return f3;
    }

    private static float z(kor kor2) {
        float f = kor2.D(23);
        float f2 = djw.a(kor2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, djw.oa(520));
        float f3 = 1.1f * f * f2;
        return DfMasteryAbilities.meleeTime(f3, kor2);
    }

    private static float A(kor kor2) {
        float f = kor2.D(23);
        float f2 = djw.f(kor2, 624);
        float f3 = djw.a(kor2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, djw.oa(521));
        float f4 = kor2.D(2);
        float f5 = 0.7f * f * f2 * f3 + f4;
        return DfMasteryAbilities.meleeTime(f5, kor2);
    }

    private static float B(kor kor2) {
        float f = kor2.aty().bWI().aup().q(192);
        float f2 = arc.fp(1);
        float f3 = arc.fp(1);
        float f4 = kor2.cdw();
        float f5 = kor2.aty().bWI().aup().q(896);
        float f6 = djw.f(kor2, 624);
        float f7 = 25.0f * (f - f2) / (100.0f - f3) + 25.0f * (f4 / 100.0f) + f5 + 250.0f * (f6 - 0.5f);
        return f7;
    }

    private static float C(kor kor2) {
        float f = 1.033f;
        return f;
    }

    private static float D(kor kor2) {
        float f = kor2.aty().bWI().aup().q(208);
        float f2 = arc.fp(1);
        float f3 = arc.fp(1);
        float f4 = kor2.cdw();
        float f5 = 7.5f + 8.0f * (f - f2) / (100.0f - f3) + 21.0f * f4 / 100.0f;
        return f5;
    }

    private static float E(kor kor2) {
        float f = kor2.D(2);
        float f2 = djw.a(kor2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, djw.oa(525));
        float f3 = 0.5f * f * f2;
        return f3;
    }

    private static float F(kor kor2) {
        float f;
        float f2 = f = kor2.D(23);
        return f2;
    }

    private static float G(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float H(kor kor2) {
        float f = kor2.D(4);
        float f2 = kor2.D(5);
        float f3 = kor2.cdw();
        float f4 = f + f2 * f3 / 100.0f;
        return f4;
    }

    private static float I(kor kor2) {
        float f = kor2.D(2);
        float f2 = f / 2.0f;
        return f2;
    }

    private static float J(kor kor2) {
        float f = kor2.D(8);
        float f2 = kor2.D(9);
        float f3 = kor2.cdw();
        float f4 = f + f2 * f3 / 100.0f;
        return f4;
    }

    private static float K(kor kor2) {
        float f = kor2.D(10);
        float f2 = f * 100.0f;
        return f2;
    }

    private static float L(kor kor2) {
        float f;
        float f2 = f = kor2.D(2);
        return f2;
    }

    private static float M(kor kor2) {
        float f = kor2.D(10);
        float f2 = f * 10.0f;
        return f2;
    }

    private static float N(kor kor2) {
        float f;
        float f2 = f = djw.e(kor2, 640);
        return f2;
    }

    private static float O(kor kor2) {
        float f = 25.0f;
        return f;
    }

    private static float P(kor kor2) {
        float f = kor2.D(2);
        float f2 = djw.f(kor2, 624);
        float f3 = kor2.cdw();
        float f4 = kor2.aty().bWI().aup().q(6016);
        float f5 = f * f2 * (1.0f - f3 / 133.3f) * (1.0f + f4);
        return f5;
    }

    private static float Q(kor kor2) {
        float f = djw.e(kor2, 640);
        float f2 = djw.e(kor2, 5824);
        float f3 = kor2.D(9);
        float f4 = kor2.aty().bWI().aup().q(160);
        float f5 = arc.fp(1);
        float f6 = arc.fp(1);
        float f7 = kor2.cdw();
        float f8 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f9 = kor2.aty().Gx(71899289);
        float f10 = (60.0f - f8) * (1.0f - 0.375f * (f9 / 100.0f));
        float f11 = djw.b(0.0f, f10, djw.oa(1028));
        float f12 = kor2.aty().bWI().aup().q(5968);
        float f13 = djw.d(kor2, 283437095);
        float f14 = kor2.aty().Gx(283437095);
        float f15 = djw.e(kor2, 640);
        float f16 = hhi.hd((float)kor2.cdw());
        float f17 = f16 - 3.0f;
        float f18 = djw.a(0.0f, f17, djw.oa(1028));
        float f19 = 38.9f * (f + f2) + f3 + 6.0f * (f4 - f5) / (100.0f - f6) + 5.0f * f7 / 100.0f + 1.6f * (f11 / 10.0f) + f12 + 0.5f * f13 + 5.625f * f14 * f15 / 100.0f + f18 * 10.0f - 6.6f;
        return f19;
    }

    private static float R(kor kor2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(160);
        float f3 = 0.3f * f + 0.2f * f2;
        return f3;
    }

    private static float S(kor kor2) {
        float f = kor2.D(2);
        float f2 = kor2.aty().bWI().aup().q(6016);
        float f3 = f * (1.0f + f2);
        return f3;
    }

    private static float T(kor kor2) {
        float f = kor2.D(13);
        float f2 = kor2.aty().bWI().aup().q(512);
        float f3 = kor2.aty().Gx(392588848);
        float f4 = djw.a(kor2, SFSkillExtension.ExtensionType.CONSUME_LESS_STAMINA);
        float f5 = f * 5.5f * (1.0f + f2 - 0.2f * (f3 / 100.0f)) - f4;
        return DfMasteryAbilities.bowStamina(f5, kor2);
    }

    private static float U(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float V(kor kor2) {
        float f = kor2.D(23);
        float f2 = djw.a(kor2, 1035, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_RANGED, djw.oa(1033));
        float f3 = f * f2;
        return DfMasteryAbilities.bowTime(DfRoa64SkillTiming.charge(f3, kor2), kor2);
    }

    private static float W(kor kor2) {
        float f = kor2.D(2);
        float f2 = 0.5f * f;
        return f2;
    }

    private static float X(kor kor2) {
        float f = kor2.aty().bWI().aup().q(192);
        float f2 = arc.fp(1);
        float f3 = arc.fp(1);
        float f4 = kor2.aty().Gx(469614671);
        float f5 = kor2.aty().bWI().aup().q(5984);
        float f6 = djw.f(kor2, 624);
        float f7 = 25.0f * (f - f2) / (100.0f - f3) + 25.0f * (f4 / 100.0f) + f5 + 250.0f * (f6 - 0.5f);
        return DfRoa64SkillTiming.rangedStep(f7, kor2);
    }

    private static float Y(kor kor2) {
        float f = djw.e(kor2, 640);
        float f2 = kor2.aty().bWI().aup().q(5968);
        float f3 = kor2.aty().bWI().aup().q(208);
        float f4 = kor2.aty().bWI().aup().q(160);
        float f5 = arc.fp(1);
        float f6 = arc.fp(1);
        float f7 = kor2.cdw();
        float f8 = f + f2 + 8.0f * ((f3 + f4) / 2.0f - f5) / (100.0f - f6) + 5.0f * f7 / 100.0f;
        return f8;
    }

    private static float Z(kor kor2) {
        float f = kor2.aty().bWI().aup().q(512);
        float f2 = 2.0f * (1.0f + f);
        return f2;
    }

    private static float aa(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float ab(kor kor2) {
        float f = kor2.D(4);
        float f2 = kor2.D(5);
        float f3 = kor2.cdw();
        float f4 = f + f2 * f3 / 100.0f;
        return f4;
    }

    private static float ac(kor kor2) {
        float f = kor2.D(4);
        float f2 = kor2.D(5);
        float f3 = kor2.cdw();
        float f4 = djw.c(kor2, SFSkillConstants.RelationTypes.DURABLE_SKILL);
        float f5 = kor2.aty().bWI().aup().q(800);
        float f6 = (f + f2 * f3 / 100.0f) * (1.0f + 0.25f * f4 / 100.0f) * f5;
        return f6;
    }

    private static float ad(kor kor2) {
        float f = kor2.D(8);
        float f2 = kor2.D(9);
        float f3 = djw.eT(DfNoSpellSurge.magnitudePower(kor2));
        float f4 = kor2.cdw();
        float f5 = kor2.aty().bWI().aup().q(176);
        float f6 = arc.fp(1);
        float f7 = arc.fp(1);
        float f8 = djw.c(kor2, SFSkillConstants.RelationTypes.INTENSIFY_SKILL);
        float f9 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER);
        float f10 = djw.e(kor2, 640);
        float f11 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        kor2.aty();
        float f12 = 100.0f;
        float f13 = (f11 - f12 / 5.0f) / 100.0f;
        float f14 = djw.a(0.0f, f13, djw.oa(1283));
        float f15 = kor2.aty().Gx(1036024893);
        float f16 = kor2.aty().bWI().aup().q(784);
        float f17 = (f + f2 * (0.3f * f3 / 3.0f + 0.2f * f4 / 100.0f + 0.2f * (f5 - f6) / (100.0f - f7) + 0.1f * f8 / 100.0f + 0.4f * (f9 + f10) - 0.8f * f14 + 0.1f * f15 / 100.0f)) * (1.0f + f16);
        return f17;
    }

    private static float ae(kor kor2) {
        float f = kor2.D(10);
        float f2 = kor2.aty().bWI().aup().q(496);
        float f3 = djw.c(kor2, SFSkillConstants.RelationTypes.MANA_EFFICIENCY_SKILL);
        float f4 = djw.d(kor2, 96545710);
        float f5 = kor2.aty().Gx(96545710);
        float f6 = (4.67f + 3.33f * f) * (1.0f + f2 - 0.25f * f3 / 100.0f) - 0.5f * f4 - 1.5f * f5 / 100.0f;
        return DfMasteryAbilities.oracleSpellCost(f6, kor2);
    }

    private static float af(kor kor2) {
        float f = kor2.cdw();
        float f2 = djw.c(kor2, SFSkillConstants.RelationTypes.MAGIC_SCHOOL_SKILL);
        float f3 = kor2.aty().bWI().aup().q(176);
        float f4 = kor2.D(11);
        float f5 = 0.2f * f + 0.1f * f2 + 0.2f * f3 + f4;
        return f5;
    }

    private static float ag(kor kor2) {
        float f = kor2.D(2);
        float f2 = kor2.aty().bWI().aup().q(6032);
        float f3 = f * (1.0f + f2);
        return f3;
    }

    private static float ah(kor kor2) {
        return kor2.D(2);
    }

    private static float ai(kor kor2) {
        float f;
        float f2 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        kor2.aty();
        float f3 = 100.0f;
        float f4 = 0.1f * (f2 - f3 / 5.0f) / 100.0f;
        float f5 = djw.a(0.0f, f4, djw.oa(1288));
        float f6 = kor2.aty().bWI().aup().q(5888);
        float f7 = 0.98f - f5 + f6;
        float f8 = f = djw.b(0.99f, f7, djw.oa(1288));
        return f8;
    }

    private static float aj(kor kor2) {
        float f = kor2.D(10);
        float f2 = kor2.aty().bWI().aup().q(512);
        float f3 = kor2.aty().Gx(895021136);
        float f4 = (0.67f + 1.33f * f) * (1.0f + f2 - 0.25f * f3 / 100.0f);
        return f4;
    }

    private static float ak(kor kor2) {
        float f;
        if (kor2.aty().bWI().KL() && (f = kor2.aty().bWI().aup().q(10528)) > 0.0f) {
            return f;
        }
        f = kor2.D(2);
        float f2 = 0.75f;
        float f3 = kor2.D(3);
        float f4 = djw.a(kor2, 1293, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_SPELL, djw.oa(1290));
        float f5 = f + f2 + 0.8f * f3 * f4;
        return f5;
    }

    private static float al(kor kor2) {
        float f = DfCombatTuning.spellCastSeconds(kor2);
        return f;
    }

    private static float am(kor kor2) {
        float f;
        if (kor2.aty().bWI().KL() && (f = kor2.aty().bWI().aup().q(10512)) > 0.0f) {
            return f;
        }
        f = kor2.D(3);
        float f2 = djw.a(kor2, 1293, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_SPELL, djw.oa(1292));
        float f3 = f * f2;
        return f3;
    }

    private static float an(kor kor2) {
        float f = djw.c(kor2, SFSkillConstants.RelationTypes.QUICKEN_SKILL);
        float f2 = kor2.aty().bWI().aup().q(816);
        float f3 = djw.f(kor2, 624);
        float f4 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        kor2.aty();
        float f5 = 100.0f;
        float f6 = f4 - f5 / 5.0f;
        float f7 = djw.a(0.0f, f6, djw.oa(1293));
        float f8 = 0.5f * f + f2 + 250.0f * (f3 - 0.5f) - f7;
        return f8;
    }

    private static float ao(kor kor2) {
        float f = kor2.D(8);
        float f2 = kor2.D(9);
        float f3 = djw.eT(DfNoSpellSurge.magnitudePower(kor2));
        float f4 = kor2.cdw();
        float f5 = kor2.aty().bWI().aup().q(176);
        float f6 = arc.fp(1);
        float f7 = arc.fp(1);
        float f8 = djw.c(kor2, SFSkillConstants.RelationTypes.INTENSIFY_SKILL);
        float f9 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER);
        float f10 = djw.e(kor2, 640);
        float f11 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        kor2.aty();
        float f12 = 100.0f;
        float f13 = (f11 - f12 / 5.0f) / 100.0f;
        float f14 = djw.a(0.0f, f13, djw.oa(1294));
        float f15 = kor2.aty().Gx(1036024893);
        float f16 = kor2.aty().bWI().aup().q(784);
        float f17 = (f + f2 * (0.3f * f3 / 3.0f + 0.2f * f4 / 100.0f + 0.2f * (f5 - f6) / (100.0f - f7) + 0.1f * f8 / 100.0f + 0.4f * (f9 + f10) - 0.2f * f14 + 0.1f * f15 / 100.0f)) * (1.0f + f16);
        return f17;
    }

    private static float ap(kor kor2) {
        float f = kor2.D(3);
        float f2 = djw.a(kor2, 1296, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_SPELL, djw.oa(1295));
        float f3 = f * f2;
        return f3;
    }

    private static float aq(kor kor2) {
        float f = djw.c(kor2, SFSkillConstants.RelationTypes.QUICKEN_SKILL);
        float f2 = kor2.aty().bWI().aup().q(816);
        float f3 = djw.f(kor2, 624);
        float f4 = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        kor2.aty();
        float f5 = 100.0f;
        float f6 = f4 - f5 / 5.0f;
        float f7 = djw.a(0.0f, f6, djw.oa(1296));
        float f8 = 0.5f * f + f2 + 250.0f * (f3 - 0.5f) - 0.25f * f7;
        return f8;
    }

    private static float ar(kor kor2) {
        float f = 0.5f;
        return f;
    }

    private static float as(kor kor2) {
        float f = kor2.D(4);
        float f2 = kor2.D(5);
        float f3 = kor2.D(5);
        float f4 = kor2.cdw();
        float f5 = f + f2 - f3 * f4 / 100.0f + 0.9999f;
        return f5;
    }

    private static float at(kor kor2) {
        float f;
        float f2 = kor2.D(19);
        float f3 = kor2.D(20);
        float f4 = kor2.aty().bWI().aup().q(240);
        float f5 = arc.fp(1);
        float f6 = arc.fp(1);
        float f7 = kor2.D(21);
        float f8 = kor2.cdw();
        float f9 = djw.bc(kor2);
        float f10 = f2 + f3 * (f4 - f5) / (100.0f - f6) + f7 * f8 / 100.0f + f9;
        float f11 = f = djw.b(0.99f, f10, djw.oa(1537));
        return f11;
    }

    private static float au(kor kor2) {
        if (knm.kBS) {
            return 2.0f;
        }
        float f = kor2.D(6);
        float f2 = djw.bd(kor2);
        float f3 = kor2.aty().Gx(11602389);
        float f4 = f * f2 * (1.0f - 0.33f * f3 / 100.0f);
        return DfRoa64CraftingBatch.timer(f4, kor2, true);
    }

    private static float av(kor kor2) {
        float f = kor2.D(19);
        float f2 = kor2.cdw();
        float f3 = kor2.D(21);
        float f4 = kor2.D(20);
        float f5 = kor2.aty().bWI().aup().q(240);
        float f6 = arc.fp(1);
        float f7 = arc.fp(1);
        float f8 = f + f2 * f3 / 100.0f + f4 * (f5 - f6) / (100.0f - f7);
        return f8;
    }

    private static float aw(kor kor2) {
        float f = kor2.aty().bWI().aup().q(512);
        float f2 = 0.4f * (1.0f + f);
        return f2;
    }

    private static float ax(kor kor2) {
        float f = djw.c(kor2, SFSkillConstants.RelationTypes.MASTERY_SKILL);
        float f2 = Roa64HarvestTiming.base() - Roa64HarvestTiming.masteryScale() * (f / 100.0f);
        return f2;
    }

    private static float ay(kor kor2) {
        float f = 75.0f;
        return f;
    }

    private static float az(kor kor2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(240);
        float f3 = arc.fp(1);
        float f4 = arc.fp(1);
        float f5 = 6.0f - f / 100.0f - (f2 - f3) / (100.0f - f4);
        return f5;
    }

    private static float aA(kor kor2) {
        float f = kor2.aty().bWI().aup().q(240);
        float f2 = arc.fp(1);
        float f3 = arc.fp(1);
        float f4 = kor2.cdw();
        float f5 = 0.5f + 0.2f * (f - f2) / (100.0f - f3) + 0.3f * (f4 / 100.0f);
        return f5;
    }

    private static float aB(kor kor2) {
        float f = 5.0f;
        return f;
    }

    private static float aC(kor kor2) {
        float f = 6.5f;
        return f;
    }

    private static float aD(kor kor2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(208);
        float f3 = 0.25f + 0.15f * f / 100.0f + 0.1f * f2 / 100.0f;
        return f3;
    }

    private static float aE(kor kor2) {
        float f = 2.7f;
        return f;
    }

    private static float aF(kor kor2) {
        float f = 1.0f;
        return f;
    }

    private static float aG(kor kor2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(512);
        float f3 = djw.a(kor2, SFSkillExtension.ExtensionType.GUARDSMAN);
        float f4 = djw.a(0.0f, 1.0f + f2 - f3, djw.oa(1796));
        float f5 = (2.4f - 1.1f * f / 100.0f) * f4;
        return f5;
    }

    private static float aH(kor kor2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(240);
        float f3 = 4.0f - 1.25f * f / 100.0f - 0.75f * f2 / 100.0f;
        return DfRoa64SkillTiming.revive(f3, kor2);
    }

    private static float aI(kor kor2) {
        if (kor2.gQ() == arc.aQB && knm.kBU) {
            return 2.0f;
        }
        float f = kor2.cdw();
        float f2 = 150.0f - 30.0f * f / 100.0f;
        return f2;
    }

    private static float aJ(kor kor2) {
        float f = 60.0f;
        return f;
    }

    private static float aK(kor kor2) {
        float f = 2.033f;
        return f;
    }

    private static float aL(kor kor2) {
        float f = kor2.cdw();
        float f2 = 8.0f + 8.0f * f / 100.0f;
        return f2;
    }

    private static float aM(kor kor2) {
        float f = 60.0f;
        return DfRoa64StatDrinks.seconds(f, kor2);
    }

    private static float aN(kor kor2) {
        if (kor2.gQ() == arc.aSM && knm.kBT) {
            return 2.0f;
        }
        float f = 13.0f;
        return f;
    }

    private static float aO(kor kor2) {
        if (kor2.gQ() == arc.aQE && knm.kBU) {
            return 2.0f;
        }
        float f = kor2.cdw();
        float f2 = 150.0f - 30.0f * f / 100.0f;
        return f2;
    }

    private static float aP(kor kor2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(512);
        float f3 = (3.0f - 0.75f * (f / 100.0f)) * (1.0f + f2);
        return f3;
    }

    private static float aQ(kor kor2) {
        float f = kor2.aty().Gx(242689878);
        float f2 = 0.16f - 0.08f * f / 100.0f;
        return f2;
    }

    private static float aR(kor kor2) {
        float f = kor2.aty().Gx(633802931);
        float f2 = kor2.aty().bWI().aup().q(512);
        float f3 = (1.33f - 0.33f * f / 100.0f) * (1.0f + f2);
        return f3;
    }

    private static float aS(kor kor2) {
        float f = 30.0f;
        return f;
    }

    private static float aT(kor kor2) {
        float f = 120.0f;
        return f;
    }

    private static float aU(kor kor2) {
        float f = kor2.aty().Gx(163725831);
        float f2 = kor2.aty().bWI().aup().q(512);
        float f3 = (1.33f - 0.33f * f / 100.0f) * (1.0f + f2);
        return f3;
    }

    private static float aV(kor kor2) {
        float f = kor2.aty().bWI().aup().q(512);
        float f2 = 0.25f * (1.0f + f);
        return f2;
    }

    private static float aW(kor kor2) {
        if (kor2.gQ() == arc.aSZ && knm.kBW) {
            return 2.0f;
        }
        float f = kor2.cdw();
        float f2 = 240.0f - 60.0f * f / 100.0f;
        return f2;
    }

    private static float aX(kor kor2) {
        if (kor2.gQ() == arc.aSY && knm.kBW) {
            return 2.0f;
        }
        float f = 120.0f;
        return f;
    }

    private static float aY(kor kor2) {
        if (DfRoa64MountTiming.applies(kor2)) {
            return DfRoa64MountTiming.duration(kor2);
        }
        float f = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.UNSPAWN_TIMER_LENGTH);
        float f2 = kor2.cdw();
        float f3 = f * (1.0f - 0.25f * f2 / 100.0f);
        return f3;
    }

    private static float aZ(kor kor2) {
        float f;
        float f2 = f = djw.a(kor2, SFSkillFunctionConstants.SpecialCheckTypes.GUN_RELOAD_TIME);
        return f2;
    }

    private static float ba(kor kor2) {
        float f = kor2.D(19);
        float f2 = kor2.D(20);
        float f3 = kor2.aty().bWI().aup().q(240);
        float f4 = arc.fp(1);
        float f5 = arc.fp(1);
        float f6 = kor2.D(21);
        float f7 = kor2.cdw();
        float f8 = f + f2 * (f3 - f4) / (100.0f - f5) + f6 * (f7 / 100.0f);
        return f8;
    }

    private static float bs(kor kor2) {
        float f = 7.32f;
        return f;
    }

    private static float bt(kor kor2) {
        float f = 4.0f;
        return f;
    }

    private static float c(kor kor2, aax aax2) {
        float f;
        float f2 = kor2.D(19);
        float f3 = kor2.D(20);
        float f4 = kor2.aty().bWI().aup().q(240);
        float f5 = arc.fp(1);
        float f6 = arc.fp(1);
        float f7 = kor2.D(21);
        float f8 = kor2.cdw();
        float f9 = aax2.rm();
        float f10 = f2 + f3 * (f4 - f5) / (100.0f - f6) + f7 * f8 / 100.0f + f9;
        float f11 = f = djw.b(0.99f, f10, djw.oa(1537));
        return f11;
    }

    private static float d(kor kor2, aax aax2) {
        if (knm.kBS) {
            return 2.0f;
        }
        float f = kor2.D(6);
        float f2 = aax2.rn();
        float f3 = kor2.aty().Gx(11602389);
        float f4 = f * f2 * (1.0f - 0.33f * f3 / 100.0f);
        return DfRoa64CraftingBatch.estimate(f4, kor2, aax2);
    }

    private static float e(kor kor2, aax aax2) {
        float f = kor2.D(19);
        float f2 = kor2.cdw();
        float f3 = kor2.D(21);
        float f4 = kor2.D(20);
        float f5 = kor2.aty().bWI().aup().q(240);
        float f6 = arc.fp(1);
        float f7 = arc.fp(1);
        float f8 = f + f2 * f3 / 100.0f + f4 * (f5 - f6) / (100.0f - f7);
        return f8;
    }

    private static float f(kor kor2, aax aax2) {
        float f = kor2.aty().bWI().aup().q(512);
        float f2 = 0.4f * (1.0f + f);
        return f2;
    }

    private static float g(kor kor2, aax aax2) {
        float f = djw.c(kor2, SFSkillConstants.RelationTypes.MASTERY_SKILL);
        float f2 = 10.0f - 2.0f * (f / 100.0f);
        return f2;
    }

    private static float h(kor kor2, aax aax2) {
        float f = 75.0f;
        return f;
    }

    private static float i(kor kor2, aax aax2) {
        float f = kor2.cdw();
        float f2 = kor2.aty().bWI().aup().q(240);
        float f3 = arc.fp(1);
        float f4 = arc.fp(1);
        float f5 = 6.0f - f / 100.0f - (f2 - f3) / (100.0f - f4);
        return f5;
    }

    private static float j(kor kor2, aax aax2) {
        float f = kor2.aty().bWI().aup().q(240);
        float f2 = arc.fp(1);
        float f3 = arc.fp(1);
        float f4 = kor2.cdw();
        float f5 = 0.5f + 0.2f * (f - f2) / (100.0f - f3) + 0.3f * (f4 / 100.0f);
        return f5;
    }

    private static float a(kor kor2, aax aax2) {
        float f = 5.0f;
        return f;
    }

    private static float b(kor kor2, aax aax2) {
        float f = 6.5f;
        return f;
    }

    public static void aqq() {
        djw.p("sf_Duration Infinite", 257);
        djw.p("sf_Duration Instant", 258);
        djw.p("sf_Duration Long", 259);
        djw.p("sf_Duration Medium", 260);
        djw.p("sf_Duration Short", 261);
        djw.p("sf_Duration Substantial", 262);
        djw.p("sf_Force Large", 263);
        djw.p("sf_Force Large Negative", 264);
        djw.p("sf_Force Medium", 265);
        djw.p("sf_Force Medium Negative", 266);
        djw.p("sf_Force Small", 267);
        djw.p("sf_Force Small Negative", 268);
        djw.p("sf_Restart Timer Simple", 269);
        djw.p("sf_Timer Infinite", 270);
        djw.p("sf_Timer Performing", 271);
        djw.p("sf_Duration Medium Short", 272);
        djw.p("sf_Duration Medium Long", 273);
        djw.p("sf_Melee Critical Damage", 513);
        djw.p("sf_Melee Damage Magnitude", 514);
        djw.p("sf_Melee Proficiency", 515);
        djw.p("sf_Melee Restart Timer", 516);
        djw.p("sf_Melee Simple Attack Timer", 517);
        djw.p("sf_Melee Stamina Cost", 518);
        djw.p("sf_Melee Threat Check", 519);
        djw.p("sf_Melee Timer Attack", 520);
        djw.p("sf_Melee Timer Recovery", 521);
        djw.p("sf_Melee TimeStep Attack", 522);
        djw.p("sf_Melee Whirlwind Duration", 523);
        djw.p("sf_Natural Melee Magnitude", 524);
        djw.p("sf_Melee Whirlwind Blocking Timer Group", 525);
        djw.p("sf_Melee Monster Timer Attack", 526);
        djw.p("sf_Melee Power Attack Timer", 769);
        djw.p("sf_Melee Power Duration", 770);
        djw.p("sf_Melee Power Group Restart Timer", 771);
        djw.p("sf_Melee Power Magnitude", 772);
        djw.p("sf_Melee Power Mana Cost", 773);
        djw.p("sf_Melee Power Restart Timer", 774);
        djw.p("sf_Melee Power Stamina Cost", 775);
        djw.p("sf_Grenade Damage Magnitude", 1025);
        djw.p("sf_Grenade Proficiency", 1026);
        djw.p("sf_Grenade Restart Timer", 1027);
        djw.p("sf_Ranged Damage Magnitude", 1028);
        djw.p("sf_Ranged Proficiency", 1029);
        djw.p("sf_Ranged Restart Timer", 1030);
        djw.p("sf_Ranged Stamina Cost", 1031);
        djw.p("sf_Ranged Timer Attack", 1032);
        djw.p("sf_Ranged Timer Charging", 1033);
        djw.p("sf_Ranged Timer Recovery", 1034);
        djw.p("sf_Ranged TimeStep Attack", 1035);
        djw.p("sf_Throwing Damage Magnitude", 1036);
        djw.p("sf_Throwing Stamina Cost", 1037);
        djw.p("sf_Throwing Timer Attack", 1038);
        djw.p("sf_Spell Duration Linear", 1281);
        djw.p("sf_Spell Duration Standard", 1282);
        djw.p("sf_Spell Magnitude", 1283);
        djw.p("sf_Spell Mana Cost", 1284);
        djw.p("sf_Spell Proficiency", 1285);
        djw.p("sf_Spell Restart Timer", 1286);
        djw.p("sf_Spell Restart Timer Group", 1287);
        djw.p("sf_Spell Skill Check", 1288);
        djw.p("sf_Spell Stamina Cost", 1289);
        djw.p("sf_Spell Timer Blocking", 1290);
        djw.p("sf_Spell Timer Casting", 1291);
        djw.p("sf_Spell Timer Charging", 1292);
        djw.p("sf_Spell TimeStep Charging", 1293);
        djw.p("sf_Spell Magnitude Disencumbered", 1294);
        djw.p("sf_Spell Timer Charging Disencumbered", 1295);
        djw.p("sf_Spell TimeStep Charging Disencumbered", 1296);
        djw.p("sf_Spell Ray Blocking Timer", 1297);
        djw.p("sf_Spell Duration Linear Inverse", 1298);
        djw.p("sf_Crafting Skill Check", 1537);
        djw.p("sf_Crafting Timer", 1538);
        djw.p("sf_Harvesting Skill Check", 1539);
        djw.p("sf_Harvesting Stamina Cost", 1540);
        djw.p("sf_Harvesting Timer", 1541);
        djw.p("sf_Repairing Magnitude", 1542);
        djw.p("sf_Repairing Timer", 1543);
        djw.p("sf_Skinning Skill Check", 1544);
        djw.p("sf_Skinning Timer", 1545);
        djw.p("sf_Digging Timer", 1546);
        djw.p("sf_Gank Success Rate", 1793);
        djw.p("sf_Gank Timer Attack", 1794);
        djw.p("sf_Gank Timer Charging", 1795);
        djw.p("sf_Parry Stamina Loss", 1796);
        djw.p("sf_Revive Timer", 1797);
        djw.p("sf_Bindstone Recall Timer", 2049);
        djw.p("sf_Consume Blocking Timer", 2050);
        djw.p("sf_Consume Skill Timer", 2051);
        djw.p("sf_Disable Parry Duration", 2052);
        djw.p("sf_Drink Blocking Timer", 2053);
        djw.p("sf_Enchantment Timer", 2054);
        djw.p("sf_House Recall Timer", 2055);
        djw.p("sf_Jump Stamina Cost", 2056);
        djw.p("sf_Riding Stamina Loss", 2057);
        djw.p("sf_Sprint Stamina Loss", 2058);
        djw.p("sf_Stuck Timer", 2059);
        djw.p("sf_Summon Player Timer", 2060);
        djw.p("sf_Swim Fast Stamina Loss", 2061);
        djw.p("sf_Swim Slow Stamina Loss", 2062);
        djw.p("sf_Teleport Anchor Timer", 2063);
        djw.p("sf_Teleport Timer", 2064);
        djw.p("sf_Unspawn Timer", 2065);
        djw.p("sf_Fire Cannon Restart Timer", 2066);
        djw.p("sf_Digging Skill Check", 2067);
        djw.p("sf_Pray Timer", 2068);
        djw.p("sf_Fire Depth Charge Restart Timer", 2070);
    }

    private static float a(kor kor2, SFSkillConstants.RelationTypes relationTypes) {
        int n = lji.a((int)kor2.gQ(), (SFSkillConstants.RelationTypes)relationTypes);
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)("checkRelatedSkillExistence() Skill '" + kor2.getName() + "' doesn't have skillrelation " + relationTypes));
            return 0.0f;
        }
        if (kor2.aty().oG(n)) {
            return 1.0f;
        }
        return 0.0f;
    }

    private static float d(kor kor2, int n) {
        if (kor2.aty().oG(n)) {
            return 1.0f;
        }
        return 0.0f;
    }

    private static boolean bb(kor kor2) {
        if (kor2.aty() == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"checkSkillObject() SkillManager is null.");
            return false;
        }
        if (kor2.aty().bWI() == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"checkSkillObject() SkillOwner is null.");
            return false;
        }
        return true;
    }

    private static float bc(kor kor2) {
        if (kor2 instanceof loa) {
            aax aax2 = djw.e((loa)kor2);
            if (aax2 == null) {
                dkh.c((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDifficulty() RecipeCrafting is null for skill '" + kor2.getName() + "'"));
                return 0.0f;
            }
            return aax2.rm();
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDifficulty() Skill '" + kor2.getName() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float bd(kor kor2) {
        if (kor2 instanceof loa) {
            aax aax2 = djw.e((loa)kor2);
            if (aax2 == null) {
                dkh.c((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDurationMultiplier() RecipeCrafting is null for skill '" + kor2.getName() + "'"));
                return 0.0f;
            }
            return aax2.rn();
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDurationMultiplier() Skill '" + kor2.getName() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float be(kor kor2) {
        if (kor2 instanceof loa) {
            aax aax2 = djw.e((loa)kor2);
            if (aax2 == null) {
                dkh.c((int)5, (String)"SFSkillFunction", (String)("getCraftingSkillLevel(1) RecipeCrafting is null for skill '" + kor2.getName() + "'"));
                return 0.0f;
            }
            return euj.a((loa)((loa)kor2), (aax)aax2);
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("getCraftingSkillLevel(1) Skill '" + kor2.getName() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float k(kor kor2, aax aax2) {
        assert (aax2 != null);
        if (kor2 instanceof loa) {
            return euj.a((loa)((loa)kor2), (aax)aax2);
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("getCraftingSkillLevel(2) Skill '" + kor2.getName() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float a(kor kor2, SFSkillExtension.ExtensionType extensionType) {
        assert (extensionType != null);
        if (!kor2.aty().bWI().atA().d(extensionType)) {
            return 0.0f;
        }
        switch (jts.NT[extensionType.ordinal()]) {
            case 1: {
                return 1.0f;
            }
            case 2: {
                return 0.75f;
            }
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("getExtensionValue() Invalid extensiontype provided: " + extensionType));
        return 0.0f;
    }

    private static float bf(kor kor2) {
        bkw bkw2;
        if (!kor2.aty().bWI().bbg()) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"getGunReloadTime() SkillOwner is not player.");
            return 0.0f;
        }
        int n = 0;
        if (kor2.cdE()) {
            bkw2 = (bkw)kor2.aty().bWI().eQ();
            if (!bkw2.QK() && !bkw2.QL()) {
                dkh.c((int)5, (String)"SFSkillFunction", (String)"getGunReloadTime() SkillOwner is not controlling a gun or a guntank.");
                return 0.0f;
            }
            n = bkw2.QF();
        } else {
            bkw2 = (ltk)kor2.aty().bWI().eQ();
            if (!bkw2.QK() && !bkw2.QL()) {
                dkh.c((int)5, (String)"SFSkillFunction", (String)"getGunReloadTime() SkillOwner is not controlling a gun or a guntank.");
                return 0.0f;
            }
            n = bkw2.QF();
        }
        bkw2 = (cvt)hsj.bvV().get(n);
        if (bkw2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)("getGunReloadTime() Could not find cannoninfo for '" + ResourceTree.getName(n) + "'"));
            assert (false);
            return 0.0f;
        }
        return bkw2.akr();
    }

    private static float a(float f, float f2, boolean bl) {
        if (f >= f2) {
            return f;
        }
        return f2;
    }

    private static float b(float f, float f2, boolean bl) {
        if (f <= f2) {
            return f;
        }
        return f2;
    }

    private static float eT(float f) {
        if (f < 1.0f || f > 100.0f) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"getPowerGroupValue() SkillLevel is invalid.");
            return 0.0f;
        }
        if (f < 25.0f) {
            return 0.0f;
        }
        if (f < 50.0f) {
            return 1.0f;
        }
        if (f < 75.0f) {
            return 2.0f;
        }
        if (f < 100.0f) {
            return 3.0f;
        }
        return 18.0f;
    }

    private static aax e(loa loa2) {
        lca lca2 = loa2.cnW();
        if (lca2.dBD <= 0) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)("getRecipeCrafting() CraftingResourceType is not set in skill '" + loa2.getName() + "'"));
            return null;
        }
        int n = lca2.dBD;
        aax aax2 = euj.aN((int)loa2.gQ(), (int)n);
        if (aax2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)("getRecipeCrafting() No RecipeCrafting found for resource '" + ResourceTree.getName(n) + "'"));
            return null;
        }
        return aax2;
    }

    private static kor b(kor kor2, SFSkillConstants.RelationTypes relationTypes) {
        int n = lji.a((int)kor2.gQ(), (SFSkillConstants.RelationTypes)relationTypes);
        if (n > 0) {
            return kor2.aty().jm(n);
        }
        return null;
    }

    private static float c(kor kor2, SFSkillConstants.RelationTypes relationTypes) {
        kor kor3 = djw.b(kor2, relationTypes);
        if (kor3 == null) {
            if (SFSkillConstants.RelationTypes.isImportantRelation((SFSkillConstants.RelationTypes)relationTypes)) {
                // empty if block
            }
            return 0.0f;
        }
        return kor3.cdw();
    }

    private static float a(kor kor2, SFSkillConstants.RelationTypes relationTypes, int n) {
        kor kor3 = djw.b(kor2, relationTypes);
        if (kor3 == null) {
            if (SFSkillConstants.RelationTypes.isImportantRelation((SFSkillConstants.RelationTypes)relationTypes)) {
                dkh.c((int)5, (String)"SFSkillFunction", (String)("getRelatedSkillProperty() RelatedSkill '" + relationTypes.name() + "' was not found for skill '" + kor2.getName() + "'"));
            }
            return 0.0f;
        }
        return kor3.D(n);
    }

    private static float a(kor kor2, SFSkillFunctionConstants.SpecialCheckTypes specialCheckTypes) {
        switch (jts.dHJ[specialCheckTypes.ordinal()]) {
            case 1: {
                return djw.bf(kor2);
            }
            case 2: {
                return djw.bg(kor2);
            }
            case 3: {
                return djw.bh(kor2);
            }
            case 4: {
                if (kor2 instanceof bib) {
                    return djw.a((bib)kor2);
                }
                dkh.c((int)5, (String)"SFSkillFunction", (String)"getSpecialCheckValue() Skill is not a containerskill.");
                dkh.c((int)5, (String)"SFSkillFunction", (String)("getSpecialCheckValue() " + kor2.toString()));
                assert (false);
                return 0.0f;
            }
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)("getSpecialCheckValue() Invalid specialchecktype provided: " + specialCheckTypes));
        return 0.0f;
    }

    private static float a(kor kor2, int n, SFSkillConstants.TimeStepListTypes timeStepListTypes, boolean bl) {
        float f = djw.c(kor2, n);
        if (bl || djw.oa(n)) {
            // empty if block
        }
        return lji.a((SFSkillConstants.TimeStepListTypes)timeStepListTypes, (float)f);
    }

    private static float bg(kor kor2) {
        return kor2.aty().bWI().atL();
    }

    private static float bh(kor kor2) {
        int n = ((loa)kor2).cnW().TargetResourceType;
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)("getUnspawnTimerLength() InputParams.TargetResourceType is invalid for skill '" + kor2.getName() + "'"));
            return 0.0f;
        }
        return lft.JL(n);
    }

    private static float e(kor kor2, int n) {
        assert (kor2.cdE());
        if (kor2 instanceof bib) {
            bib bib2 = (bib)kor2;
            int n2 = bib2.Nd();
            kpw kpw2 = kor2.aty().bWI().oI(n2);
            if (kpw2 == null) {
                dkh.c((int)5, (String)"SFSkillFunction", (String)("getWeaponInfoCachePropertyValue() No weaponinfocache mapped to sessionID " + n2));
                return 0.0f;
            }
            return kpw2.D(n);
        }
        dkh.c((int)5, (String)"SFSkillFunction", (String)"getWeaponInfoCachePropertyValue() Skill is not a containerskill.");
        dkh.c((int)5, (String)"SFSkillFunction", (String)("getWeaponInfoCachePropertyValue() " + kor2.toString()));
        assert (false);
        return 0.0f;
    }

    private static float f(kor kor2, int n) {
        imm imm2 = kor2.aty().bWI().atA();
        if (imm2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)"getWeaponInfoPropertyValue() WeaponInfo object returned is null.");
            return 0.0f;
        }
        return imm2.D(n);
    }

    private static float a(bib bib2) {
        int n = bib2.Nd();
        kpw kpw2 = bib2.aty().bWI().oI(n);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)("getWeaponMagnitudeModifier() No weaponinfocache mapped to sessionID " + n));
            return 0.0f;
        }
        return lji.cn((int)kpw2.ahJ, (int)bib2.gQ());
    }

    private static float a(kor kor2, int n, float f, boolean bl) {
        if (Xl.isDescendant(kor2.gQ(), n)) {
            return f;
        }
        return 0.0f;
    }

    private static boolean oa(int n) {
        return djw.ao(0, n);
    }

    private static boolean ao(int n, int n2) {
        cxt cxt2 = lji.cl((int)n, (int)n2);
        if (cxt2 == null) {
            return false;
        }
        return cxt2.egj;
    }

    private static void p(String string, int n) {
        assert (string != null);
        assert (n > 0);
        int n2 = dzg.hG((String)string);
        if (n2 != n) {
            dkh.c((int)5, (String)"SFSkillFunction", (String)("validateSkillFunction() SkillFunctionName '" + string + "' has changed."));
            dkh.c((int)5, (String)"SFSkillFunction", (String)"validateSkillFunction() SkillFunctions must be regenerated.");
            assert (false);
        }
    }
}

