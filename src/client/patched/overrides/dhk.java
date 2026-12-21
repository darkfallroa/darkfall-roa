// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class dhk {
    private static final float cigs = 0.34f;
    private static final float wrt = 84.0f;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    private static float afe(dhf dhf2) {
        afu afu2 = dhf2.ioi().isy().gvx().adb(7492);
        float f = afu2 == null ? 0.0f : afu2.aom();
        return f > 0.0f ? 1.0f / (1.0f + f) : 1.0f;
    }

    private dhk() {
    }

    public static float aac(dhf dhf2, int n) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"computeSkillFunction() Skill is null.");
            return 0.0f;
        }
        if (!dhk.aeo(dhf2)) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"computeSkillFunction() Skill is not properly initialized.");
            return 0.0f;
        }
        int n2 = dhf2.aod();
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("computeSkillFunction() Could not find skillfunction '" + SFSkillFunctionConstants.anp((int)n) + "' for skill '" + kps.dww(n2) + "'"));
        return 0.0f;
    }

    public static float aad(dhf dhf2, int n) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"computeGeneralSkillFunction() Skill is null.");
            return 0.0f;
        }
        if (!dhk.aeo(dhf2)) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"computeGeneralSkillFunction() Skill is not properly initialized.");
            return 0.0f;
        }
        switch (n) {
            case 257: {
                return dhk.aag(dhf2);
            }
            case 258: {
                return dhk.aah(dhf2);
            }
            case 259: {
                return dhk.aai(dhf2);
            }
            case 260: {
                return dhk.aaj(dhf2);
            }
            case 261: {
                return dhk.aak(dhf2);
            }
            case 262: {
                return dhk.aal(dhf2);
            }
            case 263: {
                return dhk.aam(dhf2);
            }
            case 264: {
                return dhk.aan(dhf2);
            }
            case 265: {
                return dhk.aao(dhf2);
            }
            case 266: {
                return dhk.aap(dhf2);
            }
            case 267: {
                return dhk.aaq(dhf2);
            }
            case 268: {
                return dhk.aar(dhf2);
            }
            case 269: {
                return dhk.aas(dhf2);
            }
            case 270: {
                return dhk.aat(dhf2);
            }
            case 271: {
                return dhk.aau(dhf2);
            }
            case 272: {
                return dhk.aav(dhf2);
            }
            case 273: {
                return dhk.aaw(dhf2);
            }
            case 513: {
                return dhk.aax(dhf2);
            }
            case 514: {
                return dhk.aay(dhf2);
            }
            case 515: {
                return dhk.aaz(dhf2);
            }
            case 516: {
                return dhk.aba(dhf2);
            }
            case 517: {
                return dhk.abb(dhf2);
            }
            case 518: {
                return dhk.abc(dhf2);
            }
            case 519: {
                return dhk.abd(dhf2);
            }
            case 520: {
                return dhk.abe(dhf2);
            }
            case 521: {
                return dhk.abf(dhf2);
            }
            case 522: {
                return dhk.abg(dhf2);
            }
            case 523: {
                return dhk.abh(dhf2);
            }
            case 524: {
                return dhk.abi(dhf2);
            }
            case 525: {
                return dhk.abj(dhf2);
            }
            case 526: {
                return dhk.abk(dhf2);
            }
            case 769: {
                return dhk.abl(dhf2);
            }
            case 770: {
                return dhk.abm(dhf2);
            }
            case 771: {
                return dhk.abn(dhf2);
            }
            case 772: {
                return dhk.abo(dhf2);
            }
            case 773: {
                return dhk.abp(dhf2);
            }
            case 774: {
                return dhk.abq(dhf2);
            }
            case 775: {
                return dhk.abr(dhf2);
            }
            case 1025: {
                return dhk.abs(dhf2);
            }
            case 1026: {
                return dhk.abt(dhf2);
            }
            case 1027: {
                return dhk.abu(dhf2);
            }
            case 1028: {
                return dhk.abv(dhf2);
            }
            case 1029: {
                return dhk.abw(dhf2);
            }
            case 1030: {
                return dhk.abx(dhf2);
            }
            case 1031: {
                return dhk.aby(dhf2);
            }
            case 1032: {
                return dhk.abz(dhf2);
            }
            case 1033: {
                return dhk.aca(dhf2);
            }
            case 1034: {
                return dhk.acb(dhf2);
            }
            case 1035: {
                return dhk.acc(dhf2);
            }
            case 1036: {
                return dhk.acd(dhf2);
            }
            case 1037: {
                return dhk.ace(dhf2);
            }
            case 1038: {
                return dhk.acf(dhf2);
            }
            case 1039: {
                return dhk.acg(dhf2);
            }
            case 1281: {
                return dhk.ach(dhf2);
            }
            case 1282: {
                return dhk.aci(dhf2);
            }
            case 1283: {
                return dhk.acj(dhf2);
            }
            case 1284: {
                return dhk.ack(dhf2);
            }
            case 1285: {
                return dhk.acl(dhf2);
            }
            case 1286: {
                return dhk.acm(dhf2);
            }
            case 1287: {
                return dhk.acn(dhf2);
            }
            case 1288: {
                return dhk.aco(dhf2);
            }
            case 1289: {
                return dhk.acp(dhf2);
            }
            case 1290: {
                return dhk.acq(dhf2);
            }
            case 1291: {
                return dhk.acr(dhf2);
            }
            case 1292: {
                return dhk.acs(dhf2);
            }
            case 1293: {
                return dhk.act(dhf2);
            }
            case 1294: {
                return dhk.acu(dhf2);
            }
            case 1295: {
                return dhk.acv(dhf2);
            }
            case 1296: {
                return dhk.acw(dhf2);
            }
            case 1297: {
                return dhk.acx(dhf2);
            }
            case 1298: {
                return dhk.acy(dhf2);
            }
            case 1537: {
                return dhk.acz(dhf2);
            }
            case 1538: {
                return dhk.ada(dhf2);
            }
            case 1539: {
                return dhk.adb(dhf2);
            }
            case 1540: {
                return dhk.adc(dhf2);
            }
            case 1541: {
                return dhk.add(dhf2);
            }
            case 1542: {
                return dhk.ade(dhf2);
            }
            case 1543: {
                return dhk.adf(dhf2);
            }
            case 1544: {
                return dhk.adg(dhf2);
            }
            case 1545: {
                return dhk.adh(dhf2);
            }
            case 1546: {
                return dhk.adi(dhf2);
            }
            case 1793: {
                return dhk.adj(dhf2);
            }
            case 1794: {
                return dhk.adk(dhf2);
            }
            case 1795: {
                return dhk.adl(dhf2);
            }
            case 1796: {
                return dhk.adm(dhf2);
            }
            case 1797: {
                return dhk.adn(dhf2);
            }
            case 2049: {
                return dhk.ado(dhf2);
            }
            case 2050: {
                return dhk.adp(dhf2);
            }
            case 2051: {
                return dhk.adq(dhf2);
            }
            case 2052: {
                return dhk.adr(dhf2);
            }
            case 2053: {
                return dhk.ads(dhf2);
            }
            case 2054: {
                return dhk.adt(dhf2);
            }
            case 2055: {
                return dhk.adu(dhf2);
            }
            case 2056: {
                return dhk.adv(dhf2);
            }
            case 2057: {
                return dhk.adw(dhf2);
            }
            case 2058: {
                return dhk.adx(dhf2);
            }
            case 2059: {
                return dhk.ady(dhf2);
            }
            case 2060: {
                return dhk.adz(dhf2);
            }
            case 2061: {
                return dhk.aea(dhf2);
            }
            case 2062: {
                return dhk.aeb(dhf2);
            }
            case 2063: {
                return dhk.aec(dhf2);
            }
            case 2064: {
                return dhk.aed(dhf2);
            }
            case 2065: {
                return dhk.aee(dhf2);
            }
            case 2066: {
                return dhk.aef(dhf2);
            }
            case 2067: {
                return dhk.aeg(dhf2);
            }
            case 2068: {
                return dhk.aeh(dhf2);
            }
            case 2070: {
                return dhk.aei(dhf2);
            }
            case 2071: {
                return dhk.aej(dhf2);
            }
            case 2072: {
                return dhk.aek(dhf2);
            }
            case 2073: {
                return dhk.ael(dhf2);
            }
            case 1798: {
                return dhk.iqd();
            }
            case 2074: {
                return dhk.aem(dhf2);
            }
            case 1040: {
                return dhk.aen(dhf2);
            }
            case 274: {
                return 180.0f;
            }
            case 275: {
                return 15.0f;
            }
            case 276: {
                return qsz.ciac;
            }
            case 277: {
                return 20.0f;
            }
            case 278: {
                return 2.0f;
            }
            case 279: {
                return 2.0f;
            }
            case 280: {
                return 0.5f;
            }
            case 281: {
                return 0.8f;
            }
            case 282: {
                return 15.0f;
            }
            case 283: {
                return 60.0f;
            }
            case 284: {
                return 10.0f;
            }
            case 285: {
                return 2.0f;
            }
            case 286: {
                return 20.0f;
            }
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("computeGeneralSkillFunction() Could not find general skillfunction '" + SFSkillFunctionConstants.anp((int)n) + "'"));
        return 0.0f;
    }

    public static float aaa(dhf dhf2, int n, deh deh2) {
        if (dhf2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"computeAlternativeCraftingSkillFunction() Skill is null.");
            return 0.0f;
        }
        if (!dhk.aeo(dhf2)) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"computeAlternativeCraftingSkillFunction() Skill is not properly initialized.");
            return 0.0f;
        }
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"computeAlternativeCraftingSkillFunction() Recipe is null.");
            return 0.0f;
        }
        switch (n) {
            case 1537: {
                return dhk.aag(dhf2, deh2);
            }
            case 1538: {
                return dhk.aah(dhf2, deh2);
            }
            case 1539: {
                return dhk.aai(dhf2, deh2);
            }
            case 1540: {
                return dhk.aaj(dhf2, deh2);
            }
            case 1541: {
                return dhk.aak(dhf2, deh2);
            }
            case 1542: {
                return dhk.aal(dhf2, deh2);
            }
            case 1543: {
                return dhk.aam(dhf2, deh2);
            }
            case 1544: {
                return dhk.aan(dhf2, deh2);
            }
            case 1545: {
                return dhk.aao(dhf2, deh2);
            }
            case 1546: {
                return dhk.aap(dhf2, deh2);
            }
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("computeAlternativeCraftingSkillFunction() Could not find alternative crafting skillfunction '" + SFSkillFunctionConstants.anp((int)n) + "'"));
        return 0.0f;
    }

    public static boolean aef(int n, int n2) {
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
                    case 1040: {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean aeg(int n, int n2) {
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

    private static float aag(dhf dhf2) {
        float f = -2.0f;
        return f;
    }

    private static float aah(dhf dhf2) {
        float f = -3.0f;
        return f;
    }

    private static float aai(dhf dhf2) {
        float f = 16.0f;
        return f;
    }

    private static float aaj(dhf dhf2) {
        float f = 4.0f;
        return f;
    }

    private static float aak(dhf dhf2) {
        float f = 2.0f;
        return f;
    }

    private static float aal(dhf dhf2) {
        float f = 8.0f;
        return f;
    }

    private static float aam(dhf dhf2) {
        float f = 3.0f;
        return f;
    }

    private static float aan(dhf dhf2) {
        float f = -3.0f;
        return f;
    }

    private static float aao(dhf dhf2) {
        float f = 2.0f;
        return f;
    }

    private static float aap(dhf dhf2) {
        float f = -2.0f;
        return f;
    }

    private static float aaq(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float aar(dhf dhf2) {
        float f = -1.0f;
        return f;
    }

    private static float aas(dhf dhf2) {
        float f = 0.5f;
        return f;
    }

    private static float aat(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float aau(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float aav(dhf dhf2) {
        float f = 3.0f;
        return f;
    }

    private static float aaw(dhf dhf2) {
        float f = 6.0f;
        return f;
    }

    private static float aax(dhf dhf2) {
        float f = dhk.aag(dhf2, 656);
        float f2 = dhf2.bwk(14);
        float f3 = 10.0f * f + f2;
        return f3;
    }

    private static float aay(dhf dhf2) {
        float f = dhk.aag(dhf2, 640);
        float f2 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER);
        float f3 = dhf2.ioi().isy().gvx().adf(208);
        float f4 = SFSkillConstants.bxk(1);
        float f5 = SFSkillConstants.bxk(1);
        float f6 = dhk.aac(dhf2, SFSkillConstants.RelationTypes.DEFAULT_WEAPON_SKILL);
        float f7 = dhf2.ioi().bzw(898588411);
        float f8 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f9 = f7 - f8 + 50.0f;
        float f10 = dhk.aab(0.0f, f9, dhk.bhl(514));
        float f11 = dhf2.bwk(9);
        float f12 = SFSkillConstants.akz(dhf2.ioo());
        float f13 = dhf2.bwk(16);
        float f14 = 1.0f;
        float f15 = dhk.aag(dhf2, 640);
        float f16 = 4.0f;
        float f17 = f16 - 3.0f;
        float f18 = dhk.aaa(0.0f, f17, dhk.bhl(514));
        float f19 = dhk.aae(dhf2, 494384980);
        float f20 = f19 * 1.5f;
        float f21 = 38.9f * (f + f2) + 6.0f * (f3 - f4) / (100.0f - f5) + 6.0f * (f6 / 100.0f) + 0.75f * f10 / 10.0f + f11 + f12 * f13 / 100.0f + 5.0f * f14 * f15 / 100.0f + f20 - 6.6f;
        return f21;
    }

    private static float aaz(dhf dhf2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(208);
        float f3 = 0.3f * f + 0.2f * f2;
        return f3;
    }

    private static float aba(dhf dhf2) {
        float f = dhf2.bwk(2);
        float f2 = dhf2.ioi().isy().gvx().adf(6000);
        float f3 = dhk.aaa(dhf2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, dhk.bhl(516));
        float f4 = f * (1.0f + f2) * f3;
        return f4;
    }

    private static float abb(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float abc(dhf dhf2) {
        float f = dhf2.bwk(13);
        float f2 = dhf2.ioi().isy().gvx().adf(512);
        float f3 = 2.5f * f * (1.0f + f2);
        return f3;
    }

    private static float abd(dhf dhf2) {
        float f = dhk.aag(dhf2, 688);
        float f2 = dhf2.bwk(17);
        float f3 = 0.25f * f + f2;
        return f3;
    }

    private static float abe(dhf dhf2) {
        float f = dhf2.bwk(23);
        float f2 = dhk.aaa(dhf2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, dhk.bhl(520));
        float f3 = 1.1f * f * f2 * dhk.afe(dhf2);
        return f3;
    }

    private static float abf(dhf dhf2) {
        float f = dhf2.bwk(23);
        float f2 = dhk.aah(dhf2, 624);
        float f3 = dhk.aaa(dhf2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, dhk.bhl(521));
        float f4 = dhf2.bwk(2);
        float f5 = 0.7f * f * f2 * f3 * dhk.afe(dhf2) + f4;
        return f5;
    }

    private static float abg(dhf dhf2) {
        float f = dhf2.ioi().isy().gvx().adf(192);
        float f2 = SFSkillConstants.bxk(1);
        float f3 = SFSkillConstants.bxk(1);
        float f4 = dhf2.ioo();
        float f5 = dhf2.ioi().isy().gvx().adf(896);
        float f6 = dhk.aah(dhf2, 624);
        float f7 = 25.0f * (f - f2) / (100.0f - f3) + 25.0f * (f4 / 100.0f) + f5 + 250.0f * (f6 - 0.5f);
        return f7;
    }

    private static float abh(dhf dhf2) {
        float f = 1.033f;
        return f;
    }

    private static float abi(dhf dhf2) {
        float f = dhf2.ioi().isy().gvx().adf(208);
        float f2 = SFSkillConstants.bxk(1);
        float f3 = SFSkillConstants.bxk(1);
        float f4 = dhf2.ioo();
        float f5 = 7.5f + 8.0f * (f - f2) / (100.0f - f3) + 21.0f * f4 / 100.0f;
        return f5;
    }

    private static float abj(dhf dhf2) {
        float f = dhf2.bwk(2);
        float f2 = dhk.aaa(dhf2, 522, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_MELEE, dhk.bhl(525));
        float f3 = 0.5f * f * f2;
        return f3;
    }

    private static float abk(dhf dhf2) {
        float f;
        float f2 = f = dhf2.bwk(23);
        return f2;
    }

    private static float abl(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float abm(dhf dhf2) {
        float f = dhf2.bwk(4);
        float f2 = dhf2.bwk(5);
        float f3 = dhf2.ioo();
        float f4 = f + f2 * f3 / 100.0f;
        return f4;
    }

    private static float abn(dhf dhf2) {
        float f = dhf2.bwk(2);
        float f2 = f / 2.0f;
        return f2;
    }

    private static float abo(dhf dhf2) {
        float f = dhf2.bwk(8);
        float f2 = dhf2.bwk(9);
        float f3 = dhf2.ioo();
        float f4 = f + f2 * f3 / 100.0f;
        return f4;
    }

    private static float abp(dhf dhf2) {
        float f = dhf2.bwk(10);
        float f2 = f * 100.0f;
        return f2;
    }

    private static float abq(dhf dhf2) {
        float f;
        float f2 = f = dhf2.bwk(2);
        return f2;
    }

    private static float abr(dhf dhf2) {
        float f = dhf2.bwk(10);
        float f2 = f * 10.0f;
        return f2;
    }

    private static float abs(dhf dhf2) {
        float f;
        float f2 = f = dhk.aag(dhf2, 640);
        return f2;
    }

    private static float abt(dhf dhf2) {
        float f = 25.0f;
        return f;
    }

    private static float abu(dhf dhf2) {
        float f = dhf2.bwk(2);
        float f2 = dhk.aah(dhf2, 624);
        float f3 = dhf2.ioo();
        float f4 = dhf2.ioi().isy().gvx().adf(6016);
        float f5 = f * f2 * (1.0f - f3 / 133.3f) * (1.0f + f4);
        return f5;
    }

    private static float abv(dhf dhf2) {
        float f = dhk.aag(dhf2, 640);
        float f2 = dhk.aag(dhf2, 5824);
        float f3 = dhf2.bwk(9);
        float f4 = dhf2.ioi().isy().gvx().adf(160);
        float f5 = SFSkillConstants.bxk(1);
        float f6 = SFSkillConstants.bxk(1);
        float f7 = dhf2.ioo();
        float f8 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f9 = dhf2.ioi().bzw(71899289);
        float f10 = (60.0f - f8) * (1.0f - 0.375f * (f9 / 100.0f));
        float f11 = dhk.aab(0.0f, f10, dhk.bhl(1028));
        float f12 = dhf2.ioi().isy().gvx().adf(5968);
        float f13 = 1.0f;
        float f14 = 1.0f;
        float f15 = dhk.aag(dhf2, 640);
        float f16 = 4.0f;
        float f17 = f16 - 3.0f;
        float f18 = dhk.aaa(0.0f, f17, dhk.bhl(1028));
        float f19 = dhk.aae(dhf2, SFSkillConstants.wgh);
        float f20 = f19 * 1.5f;
        float f21 = 38.9f * (f + f2) + f3 + 6.0f * (f4 - f5) / (100.0f - f6) + 5.0f * f7 / 100.0f + 1.6f * (f11 / 10.0f) + f12 + 0.5f * f13 + 5.625f * f14 * f15 / 100.0f + f20 - 6.6f;
        return f21 *= 1.0f + f18 * 0.05f;
    }

    private static float abw(dhf dhf2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(160);
        float f3 = 0.3f * f + 0.2f * f2;
        return f3;
    }

    private static float abx(dhf dhf2) {
        float f = dhf2.bwk(2);
        float f2 = dhf2.ioi().isy().gvx().adf(6016);
        float f3 = f * (1.0f + f2);
        return f3;
    }

    private static float aby(dhf dhf2) {
        float f = dhf2.bwk(13);
        float f2 = dhf2.ioi().isy().gvx().adf(512);
        float f3 = 100.0f;
        float f4 = dhk.aaa(dhf2, SFSkillExtension.ExtensionType.CONSUME_LESS_STAMINA);
        float f5 = f * 5.5f * (1.0f + f2 - 0.2f * (f3 / 100.0f)) - f4;
        return f5;
    }

    private static float abz(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float aca(dhf dhf2) {
        float f;
        float f2 = dhf2.bwk(23);
        float f3 = dhk.aaa(dhf2, 1035, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_RANGED, dhk.bhl(1033));
        float f4 = 1.0f - (dhk.aah(dhf2, 624) - 0.5f);
        float f5 = f2 * f3 * f4;
        afu afu2 = dhf2.ioi().isy().gvx().adb(7488);
        float f6 = f = afu2 == null ? 0.0f : afu2.aom();
        if (f > 0.0f) {
            f5 *= Math.max(0.34f, 1.0f - f);
        }
        return f5;
    }

    private static float acb(dhf dhf2) {
        float f = dhf2.bwk(2);
        float f2 = 0.5f * f;
        return f2;
    }

    private static float acc(dhf dhf2) {
        float f = dhf2.ioi().isy().gvx().adf(192);
        float f2 = SFSkillConstants.bxk(1);
        float f3 = SFSkillConstants.bxk(1);
        float f4 = 100.0f;
        float f5 = dhf2.ioi().isy().gvx().adf(5984);
        float f6 = 0.5f;
        float f7 = 25.0f * (f - f2) / (100.0f - f3) + 25.0f * (f4 / 100.0f) + f5 + 250.0f * (f6 - 0.5f);
        return f7;
    }

    private static float acd(dhf dhf2) {
        float f = dhk.aag(dhf2, 640);
        float f2 = dhf2.ioi().isy().gvx().adf(5968);
        float f3 = dhf2.ioi().isy().gvx().adf(208);
        float f4 = dhf2.ioi().isy().gvx().adf(160);
        float f5 = SFSkillConstants.bxk(1);
        float f6 = SFSkillConstants.bxk(1);
        float f7 = dhf2.ioo();
        float f8 = f + f2 + 8.0f * ((f3 + f4) / 2.0f - f5) / (100.0f - f6) + 5.0f * f7 / 100.0f;
        return f8;
    }

    private static float ace(dhf dhf2) {
        float f = dhf2.ioi().isy().gvx().adf(512);
        float f2 = 2.0f * (1.0f + f);
        return f2;
    }

    private static float acf(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float acg(dhf dhf2) {
        int n = dhf2.ioi().isy().haf().gdu;
        float f = dhf2.bwk(2);
        float f2 = 1.0f;
        if (n == SFResourceConstants.ugl) {
            f2 = 5.0f;
        }
        float f3 = f * f2;
        return f3;
    }

    private static float ach(dhf dhf2) {
        float f = dhf2.bwk(4);
        float f2 = dhf2.bwk(5);
        float f3 = dhf2.ioo();
        float f4 = f + f2 * f3 / 100.0f;
        return f4;
    }

    private static float aci(dhf dhf2) {
        SFSkillConstants.MagicSkillModeTypes magicSkillModeTypes;
        float f = dhf2.bwk(4);
        float f2 = dhf2.bwk(5);
        float f3 = dhf2.ioo();
        float f4 = dhk.aac(dhf2, SFSkillConstants.RelationTypes.DURABLE_SKILL);
        float f5 = dhf2.ioi().isy().gvx().adf(800);
        float f6 = (f + f2 * f3 / 100.0f) * (1.0f + 0.25f * f4 / 100.0f) * f5;
        if (dhf2.ioi().bzh(SFSkillConstants.wgg) && ((magicSkillModeTypes = SFSkillConstants.MagicSkillModeTypes.getMagicSkillModeTypeFromSkillType((int)dhf2.SkillType)) == SFSkillConstants.MagicSkillModeTypes.MODE_BUFF || magicSkillModeTypes == SFSkillConstants.MagicSkillModeTypes.MODE_DEBUFF)) {
            f6 *= 1.33f;
        }
        f6 *= dhk.aaf(dhf2, 1468);
        if (dhf2.iow().equals((Object)SFSkillConstants.MagicSkillModeTypes.MODE_DEBUFF) && f6 > 60.0f) {
            return 60.0f;
        }
        return f6;
    }

    private static float acj(dhf dhf2) {
        SFActiveSkill sFActiveSkill = null;
        if (dhf2 instanceof SFActiveSkill) {
            sFActiveSkill = (SFActiveSkill)dhf2;
        }
        boolean bl = sFActiveSkill != null && sFActiveSkill.ils();
        float f = dhf2.bwk(8);
        float f2 = dhf2.bwk(9);
        float f3 = 4.0f;
        float f4 = dhf2.ioo();
        float f5 = dhf2.ioi().isy().gvx().adf(176);
        float f6 = SFSkillConstants.bxk(1);
        float f7 = SFSkillConstants.bxk(1);
        float f8 = dhk.aad(dhf2, SFSkillConstants.RelationTypes.INTENSIFY_SKILL);
        float f9 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER);
        float f10 = dhk.aag(dhf2, 640);
        float f11 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        if (bl) {
            f11 = 20.0f;
        }
        float f12 = dhf2.ioi().bzw(433692538);
        if (bl) {
            f12 = 100.0f;
        }
        float f13 = (f11 - f12 / 5.0f) / 100.0f;
        float f14 = dhk.aaa(0.0f, f13, dhk.bhl(1283));
        float f15 = dhf2.ioi().bzw(1036024893);
        float f16 = dhf2.ioi().isy().gvx().adf(784);
        float f17 = (f + f2 * (0.3f * f3 / 3.0f + 0.2f * f4 / 100.0f + 0.2f * (f5 - f6) / (100.0f - f7) + 0.1f * f8 / 100.0f + 0.4f * (f9 + f10) - 0.8f * f14 + 0.1f * f15 / 100.0f)) * (1.0f + f16);
        f17 = dhk.aaa(0.0f, f17, false);
        return f17;
    }

    private static float ack(dhf dhf2) {
        float f;
        float f2 = dhf2.bwk(10);
        float f3 = dhf2.ioi().isy().gvx().adf(496);
        float f4 = dhk.aac(dhf2, SFSkillConstants.RelationTypes.MANA_EFFICIENCY_SKILL);
        float f5 = dhk.aae(dhf2, 96545710);
        float f6 = 100.0f;
        float f7 = f = (4.67f + 3.33f * f2) * (1.0f + f3 - 0.25f * f4 / 100.0f) - 0.5f * f5 - 1.5f * f6 / 100.0f;
        float f8 = dhk.aaf(dhf2, 1451);
        f = f7 * (2.0f - f8);
        return f;
    }

    private static float acl(dhf dhf2) {
        float f = dhf2.ioo();
        float f2 = dhk.aac(dhf2, SFSkillConstants.RelationTypes.MAGIC_SCHOOL_SKILL);
        float f3 = dhf2.ioi().isy().gvx().adf(176);
        float f4 = dhf2.bwk(11);
        float f5 = 0.2f * f + 0.1f * f2 + 0.2f * f3 + f4;
        return f5;
    }

    private static float acm(dhf dhf2) {
        float f = dhf2.bwk(2);
        float f2 = dhf2.ioi().isy().gvx().adf(6032);
        float f3 = f * (1.0f + f2);
        return f3;
    }

    private static float acn(dhf dhf2) {
        float f = dhf2.bwk(2);
        if (dhf2.aod() == SFSkillConstants.whi) {
            f = 20.0f;
        }
        return f;
    }

    private static float aco(dhf dhf2) {
        float f = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f2 = dhf2.ioi().bzw(433692538);
        float f3 = 0.1f * (f - f2 / 5.0f) / 100.0f;
        float f4 = dhk.aaa(0.0f, f3, dhk.bhl(1288));
        float f5 = dhf2.ioi().isy().gvx().adf(5888);
        float f6 = 0.98f - f4 + f5;
        float f7 = dhk.aab(0.99f, f6, dhk.bhl(1288));
        return f7;
    }

    private static float acp(dhf dhf2) {
        float f = dhf2.bwk(10);
        float f2 = dhf2.ioi().isy().gvx().adf(512);
        float f3 = 100.0f;
        float f4 = (0.67f + 1.33f * f) * (1.0f + f2 - 0.25f * f3 / 100.0f);
        return f4;
    }

    private static float acq(dhf dhf2) {
        float f;
        if (dhf2.ioi().isy().dpd() && (f = dhf2.ioi().isy().gvx().adf(10528)) > 0.0f) {
            return f;
        }
        f = dhf2.bwk(2);
        float f2 = dhk.aad(dhf2, 1291);
        float f3 = dhf2.bwk(3);
        float f4 = dhk.aaa(dhf2, 1293, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_SPELL, dhk.bhl(1290));
        float f5 = f + f2 + 0.8f * f3 * f4;
        if (dhf2.iow().equals((Object)SFSkillConstants.MagicSkillModeTypes.MODE_DEBUFF) && f5 > 60.0f) {
            return 60.0f;
        }
        return f5;
    }

    private static float acr(dhf dhf2) {
        float f = 0.75f;
        return f;
    }

    private static float acs(dhf dhf2) {
        float f;
        if (dhf2.ioi().isy().dpd() && (f = dhf2.ioi().isy().gvx().adf(10512)) > 0.0f) {
            return f;
        }
        f = dhf2.bwk(3);
        float f2 = dhk.aaa(dhf2, 1293, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_SPELL, dhk.bhl(1292));
        float f3 = f * f2;
        return f3;
    }

    private static float act(dhf dhf2) {
        float f = dhk.aac(dhf2, SFSkillConstants.RelationTypes.QUICKEN_SKILL);
        float f2 = dhf2.ioi().isy().gvx().adf(816);
        float f3 = dhk.aah(dhf2, 624);
        float f4 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f5 = dhf2.ioi().bzw(433692538);
        float f6 = f4 - f5 / 5.0f;
        float f7 = dhk.aaa(0.0f, f6, dhk.bhl(1293));
        float f8 = 0.5f * f + f2 + 250.0f * (f3 - 0.5f) - f7;
        return f8;
    }

    private static float acu(dhf dhf2) {
        boolean bl = false;
        if (dhf2 instanceof SFActiveSkill && ((SFActiveSkill)dhf2).ils()) {
            bl = true;
        }
        float f = dhf2.bwk(8);
        float f2 = dhf2.bwk(9);
        float f3 = 10.0f;
        float f4 = dhf2.ioo();
        float f5 = dhf2.ioi().isy().gvx().adf(176);
        float f6 = SFSkillConstants.bxk(1);
        float f7 = SFSkillConstants.bxk(1);
        float f8 = dhk.aac(dhf2, SFSkillConstants.RelationTypes.INTENSIFY_SKILL);
        float f9 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.WEAPON_MAGNITUDE_MODIFIER);
        float f10 = dhk.aag(dhf2, 640);
        float f11 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        if (bl) {
            f11 = 20.0f;
        }
        float f12 = dhf2.ioi().bzw(433692538);
        if (bl) {
            f12 = 100.0f;
        }
        float f13 = (f11 - f12 / 5.0f) / 100.0f;
        float f14 = dhk.aaa(0.0f, f13, dhk.bhl(1294));
        float f15 = dhf2.ioi().bzw(1036024893);
        float f16 = dhf2.ioi().isy().gvx().adf(784);
        float f17 = (f + f2 * (0.3f * f3 / 3.0f + 0.2f * f4 / 100.0f + 0.2f * (f5 - f6) / (100.0f - f7) + 0.1f * f8 / 100.0f + 0.4f * (f9 + f10) - 0.2f * f14 + 0.1f * f15 / 100.0f)) * (1.0f + f16);
        f17 = dhk.aaa(0.0f, f17, false);
        return f17;
    }

    private static float acv(dhf dhf2) {
        float f = dhf2.bwk(3);
        float f2 = dhk.aaa(dhf2, 1296, SFSkillConstants.TimeStepListTypes.TIMESTEPLIST_SPELL, dhk.bhl(1295));
        float f3 = f * f2;
        return f3;
    }

    private static float acw(dhf dhf2) {
        float f = dhk.aac(dhf2, SFSkillConstants.RelationTypes.QUICKEN_SKILL);
        float f2 = dhf2.ioi().isy().gvx().adf(816);
        float f3 = dhk.aah(dhf2, 624);
        float f4 = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.TOTAL_ENCUMBRANCE);
        float f5 = dhf2.ioi().bzw(433692538);
        float f6 = f4 - f5 / 5.0f;
        float f7 = dhk.aaa(0.0f, f6, dhk.bhl(1296));
        float f8 = 0.5f * f + f2 + 250.0f * (f3 - 0.5f) - 0.25f * f7;
        return f8;
    }

    private static float acx(dhf dhf2) {
        float f = 0.5f;
        return f;
    }

    private static float acy(dhf dhf2) {
        float f = dhf2.bwk(4);
        float f2 = dhf2.bwk(5);
        float f3 = dhf2.bwk(5);
        float f4 = dhf2.ioo();
        float f5 = f + f2 - f3 * f4 / 100.0f + 0.9999f;
        return f5;
    }

    private static float acz(dhf dhf2) {
        float f;
        float f2 = dhf2.bwk(19);
        float f3 = dhf2.bwk(20);
        float f4 = dhf2.ioi().isy().gvx().adf(240);
        float f5 = SFSkillConstants.bxk(1);
        float f6 = SFSkillConstants.bxk(1);
        float f7 = dhf2.bwk(21);
        float f8 = dhf2.ioo();
        float f9 = dhk.aep(dhf2);
        float f10 = f2 + f3 * (f4 - f5) / (100.0f - f6) + f7 * f8 / 100.0f + f9;
        float f11 = f = dhk.aab(0.99f, f10, dhk.bhl(1537));
        return f11;
    }

    private static float ada(dhf dhf2) {
        if (ddt.txi) {
            return 2.0f;
        }
        float f = dhf2.bwk(6);
        float f2 = dhk.aeq(dhf2);
        float f3 = dhf2.ioi().bzw(11602389);
        float f4 = f * f2 * (1.0f - 0.33f * f3 / 100.0f) * 0.125f;
        float f5 = 1.0f;
        css css2 = dhf2.ioi().isy();
        if (css2 instanceof cuu) {
            List list = ((cuu)css2).hfl().ijo();
            for (SFSessionHandler sFSessionHandler : list) {
                if (!(sFSessionHandler instanceof dfv) || ((dfv)sFSessionHandler).ijd()) continue;
                f5 = 5.0f;
            }
        }
        f4 *= f5;
        return f4 *= dhk.aff(dhf2);
    }

    private static float aff(dhf dhf2) {
        aiq aiq2;
        css css2 = dhf2.ioi().isy();
        int n = css2 instanceof cux ? ((aiq2 = ((cux)css2).bes()) == null ? 0 : aiq2.erb(5)) : rpj.fhv((int)5);
        return qbx.fht((int)n);
    }

    private static float adb(dhf dhf2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(240);
        float f3 = (0.073737f * f + 50.12626f) / 100.0f + (0.206364f * f2 + 12.73636f) / 100.0f;
        return f3;
    }

    private static float adc(dhf dhf2) {
        float f = dhf2.ioi().isy().gvx().adf(512);
        float f2 = 0.2f * (1.0f + f);
        if (dhf2.SkillType == SFSkillConstants.wdx) {
            float f3 = (100.0f - dhf2.cce()) / 100.0f * 3.0f;
            f2 *= 3.0f + f3;
        }
        return f2;
    }

    private static float add(dhf dhf2) {
        float f = dhk.aac(dhf2, SFSkillConstants.RelationTypes.MASTERY_SKILL);
        float f2 = 3.0f - 1.0f * (f / 100.0f);
        return f2;
    }

    private static float ade(dhf dhf2) {
        float f = 75.0f;
        return f;
    }

    private static float adf(dhf dhf2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(240);
        float f3 = SFSkillConstants.bxk(1);
        float f4 = SFSkillConstants.bxk(1);
        float f5 = 6.0f - f / 100.0f - (f2 - f3) / (100.0f - f4);
        return f5;
    }

    private static float adg(dhf dhf2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(240);
        float f3 = (0.073737f * f + 50.12626f) / 100.0f + (0.206364f * f2 + 12.73636f) / 100.0f;
        return f3;
    }

    private static float adh(dhf dhf2) {
        float f = dhf2.cce();
        float f2 = 3.0f - 1.0f * (f / 100.0f);
        return f2;
    }

    private static float adi(dhf dhf2) {
        float f = 6.5f;
        return f;
    }

    private static float adj(dhf dhf2) {
        float f = 100.0f;
        float f2 = dhf2.ioi().isy().gvx().adf(208);
        float f3 = 0.25f + 0.15f * f / 100.0f + 0.1f * f2 / 100.0f;
        float f4 = dhf2.ioo();
        f3 = dhk.aau(f4, f3);
        return f3;
    }

    private static float adk(dhf dhf2) {
        float f = 2.7f;
        return f;
    }

    private static float adl(dhf dhf2) {
        float f = dhf2.ioi().isy().gvx().adf(6656);
        float f2 = dhk.aaa(0.1f, 1.0f - f / 100.0f, false);
        return f2;
    }

    private static float adm(dhf dhf2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(512);
        float f3 = dhk.aaa(dhf2, SFSkillExtension.ExtensionType.GUARDSMAN);
        float f4 = dhk.aaa(0.001f, 1.0f + f2 - f3, dhk.bhl(1796));
        float f5 = (2.4f - 1.1f * f / 100.0f) * f4;
        return f5;
    }

    private static float adn(dhf dhf2) {
        float f = 50.0f;
        float f2 = dhf2.ioi().isy().gvx().adf(240);
        float f3 = dhf2.ioi().isy().gvx().adf(6704);
        float f4 = dhk.aaa(0.1f, 1.0f - f3 / 100.0f, true);
        float f5 = (4.0f - 1.25f * f / 100.0f - 0.75f * f2 / 100.0f) * f4;
        float f6 = dhf2.ioo();
        f5 = dhk.aau(f6, f5);
        return f5;
    }

    private static float iqd() {
        return 5.0f;
    }

    private static float ado(dhf dhf2) {
        if (dhf2.aod() == SFSkillConstants.vxt && ddt.txk) {
            return 2.0f;
        }
        float f = 100.0f;
        float f2 = 84.0f;
        float f3 = dhf2.ioo();
        f2 = dhk.aau(f3, f2);
        return f2;
    }

    private static float adp(dhf dhf2) {
        float f = 60.0f;
        if (dhf2.aod() == SFSkillConstants.vxx) {
            f = ((SFActiveSkill)dhf2).inu();
        }
        return f;
    }

    private static float adq(dhf dhf2) {
        float f = 2.033f;
        return f;
    }

    private static float adr(dhf dhf2) {
        float f = 60.0f;
        float f2 = 5.0f + 5.0f * f / 100.0f;
        float f3 = dhf2.ioo();
        f2 = dhk.aau(f3, f2);
        return f2;
    }

    private static float ads(dhf dhf2) {
        float f = 60.0f;
        float f2 = dhf2.ioi().isy().gvx().adf(6848);
        float f3 = 1.0f - f2 / 100.0f;
        float f4 = dhk.aaa(0.1f, f * f3, false);
        return f4;
    }

    private static float adt(dhf dhf2) {
        if (dhf2.aod() == SFSkillConstants.wdp && ddt.txj) {
            return 2.0f;
        }
        float f = 1.625f;
        return f;
    }

    private static float adu(dhf dhf2) {
        if (dhf2.aod() == SFSkillConstants.vxy && ddt.txk) {
            return 2.0f;
        }
        float f = 100.0f;
        float f2 = 84.0f;
        float f3 = dhf2.ioo();
        f2 = dhk.aau(f3, f2);
        return f2;
    }

    private static float adv(dhf dhf2) {
        float f = 100.0f;
        float f2 = dhf2.ioi().isy().gvx().adf(512);
        float f3 = (3.0f - 0.75f * (f / 100.0f)) * (1.0f + f2);
        float f4 = dhf2.ioo();
        f3 = dhk.aau(f4, f3);
        return f3;
    }

    private static float adw(dhf dhf2) {
        float f = 100.0f;
        float f2 = 0.16f - 0.08f * f / 100.0f;
        float f3 = dhf2.ioo();
        f2 = dhk.aau(f3, f2);
        return f2;
    }

    private static float adx(dhf dhf2) {
        float f = 100.0f;
        float f2 = dhf2.ioi().isy().gvx().adf(512);
        float f3 = (1.33f - 0.33f * f / 100.0f) * (1.0f + f2);
        float f4 = dhf2.ioo();
        f3 = dhk.aau(f4, f3);
        return 0.9375f;
    }

    private static float ady(dhf dhf2) {
        float f = 30.0f;
        return f;
    }

    private static float adz(dhf dhf2) {
        float f = 120.0f;
        return f;
    }

    private static float aea(dhf dhf2) {
        float f = 100.0f;
        float f2 = dhf2.ioi().isy().gvx().adf(512);
        float f3 = (1.33f - 0.33f * f / 100.0f) * (1.0f + f2);
        float f4 = dhf2.ioo();
        f3 = dhk.aau(f4, f3);
        return f3;
    }

    private static float aeb(dhf dhf2) {
        float f = dhf2.ioi().isy().gvx().adf(512);
        float f2 = 0.25f * (1.0f + f);
        return f2;
    }

    private static float aec(dhf dhf2) {
        if (dhf2.aod() == SFSkillConstants.weg && ddt.txm) {
            return 2.0f;
        }
        if (dhf2.aod() == SFSkillConstants.vxu) {
            int n = dhf2.ioi().isy().gvx().adj(1296);
            return (float)dkj.caw((int)n);
        }
        float f = 100.0f;
        float f2 = 240.0f - 60.0f * f / 100.0f;
        float f3 = dhf2.ioo();
        f2 = dhk.aau(f3, f2);
        return f2;
    }

    private static float aed(dhf dhf2) {
        if ((dhf2.aod() == SFSkillConstants.wee || dhf2.aod() == SFSkillConstants.wef) && ddt.txm) {
            return 2.0f;
        }
        float f = 84.0f;
        return f;
    }

    private static float aee(dhf dhf2) {
        float f = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.UNSPAWN_TIMER_LENGTH);
        float f2 = 100.0f;
        float f3 = f * (1.0f - 0.25f * f2 / 100.0f);
        float f4 = dhf2.ioo();
        f3 = dhk.aau(f4, f3);
        return f3;
    }

    private static float aef(dhf dhf2) {
        float f;
        float f2 = f = dhk.aaa(dhf2, SFSkillFunctionConstants.SpecialCheckTypes.GUN_RELOAD_TIME);
        return f2;
    }

    private static float aeg(dhf dhf2) {
        float f = dhf2.bwk(19);
        float f2 = dhf2.bwk(20);
        float f3 = dhf2.ioi().isy().gvx().adf(240);
        float f4 = SFSkillConstants.bxk(1);
        float f5 = SFSkillConstants.bxk(1);
        float f6 = dhf2.bwk(21);
        float f7 = dhf2.ioo();
        float f8 = f + f2 * (f3 - f4) / (100.0f - f5) + f6 * (f7 / 100.0f);
        return f8;
    }

    private static float aeh(dhf dhf2) {
        float f = 7.32f;
        return f;
    }

    private static float aei(dhf dhf2) {
        float f = 4.0f;
        return f;
    }

    private static float aej(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float aek(dhf dhf2) {
        if (dhf2.aod() == SFSkillConstants.vxu && ddt.txk) {
            return 2.0f;
        }
        float f = 100.0f;
        float f2 = 84.0f;
        float f3 = dhf2.ioo();
        f2 = dhk.aau(f3, f2);
        return f2;
    }

    private static float ael(dhf dhf2) {
        float f = 0.01f;
        return f;
    }

    private static float aem(dhf dhf2) {
        float f = 1.0f;
        return f;
    }

    private static float aag(dhf dhf2, deh deh2) {
        float f;
        float f2 = dhf2.bwk(19);
        float f3 = dhf2.bwk(20);
        float f4 = dhf2.ioi().isy().gvx().adf(240);
        float f5 = SFSkillConstants.bxk(1);
        float f6 = SFSkillConstants.bxk(1);
        float f7 = dhf2.bwk(21);
        float f8 = dhf2.ioo();
        float f9 = deh2.ify();
        float f10 = f2 + f3 * (f4 - f5) / (100.0f - f6) + f7 * f8 / 100.0f + f9;
        float f11 = f = dhk.aab(0.99f, f10, dhk.bhl(1537));
        return f11;
    }

    private static float aah(dhf dhf2, deh deh2) {
        if (ddt.txi) {
            return 2.0f;
        }
        float f = dhf2.bwk(6);
        float f2 = deh2.ifz();
        float f3 = dhf2.ioi().bzw(11602389);
        float f4 = f * f2 * (1.0f - 0.33f * f3 / 100.0f) * 0.125f;
        float f5 = 1.0f;
        css css2 = dhf2.ioi().isy();
        if (css2 instanceof cuu) {
            List list = ((cuu)css2).hfl().ijo();
            for (SFSessionHandler sFSessionHandler : list) {
                if (!(sFSessionHandler instanceof dfv) || ((dfv)sFSessionHandler).ijd()) continue;
                f5 = 5.0f;
            }
        }
        f4 *= f5;
        return f4 *= dhk.aff(dhf2);
    }

    private static float aai(dhf dhf2, deh deh2) {
        float f = dhf2.bwk(19);
        float f2 = dhf2.ioo();
        float f3 = dhf2.bwk(21);
        float f4 = dhf2.bwk(20);
        float f5 = dhf2.ioi().isy().gvx().adf(240);
        float f6 = SFSkillConstants.bxk(1);
        float f7 = SFSkillConstants.bxk(1);
        float f8 = f + f2 * f3 / 100.0f + f4 * (f5 - f6) / (100.0f - f7);
        return f8;
    }

    private static float aaj(dhf dhf2, deh deh2) {
        float f = dhf2.ioi().isy().gvx().adf(512);
        float f2 = 0.2f * (1.0f + f);
        return f2;
    }

    private static float aak(dhf dhf2, deh deh2) {
        float f = dhk.aac(dhf2, SFSkillConstants.RelationTypes.MASTERY_SKILL);
        float f2 = 3.0f - 1.0f * (f / 100.0f);
        return f2;
    }

    private static float aal(dhf dhf2, deh deh2) {
        float f = 75.0f;
        return f;
    }

    private static float aam(dhf dhf2, deh deh2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(240);
        float f3 = SFSkillConstants.bxk(1);
        float f4 = SFSkillConstants.bxk(1);
        float f5 = 6.0f - f / 100.0f - (f2 - f3) / (100.0f - f4);
        return f5;
    }

    private static float aan(dhf dhf2, deh deh2) {
        float f = dhf2.ioo();
        float f2 = dhf2.ioi().isy().gvx().adf(240);
        float f3 = (0.073737f * f + 50.12626f) / 100.0f + (0.206364f * f2 + 12.73636f) / 100.0f;
        return f3;
    }

    private static float aao(dhf dhf2, deh deh2) {
        float f = dhf2.cce();
        float f2 = 3.0f - 1.0f * (f / 100.0f);
        return f2;
    }

    private static float aen(dhf dhf2) {
        float f = dhf2.bwk(2);
        return f;
    }

    private static float aap(dhf dhf2, deh deh2) {
        float f = 6.5f;
        return f;
    }

    public static void iqe() {
        dhk.aam("sf_Duration Infinite", 257);
        dhk.aam("sf_Duration Instant", 258);
        dhk.aam("sf_Duration Long", 259);
        dhk.aam("sf_Duration Medium", 260);
        dhk.aam("sf_Duration Short", 261);
        dhk.aam("sf_Duration Substantial", 262);
        dhk.aam("sf_Force Large", 263);
        dhk.aam("sf_Force Large Negative", 264);
        dhk.aam("sf_Force Medium", 265);
        dhk.aam("sf_Force Medium Negative", 266);
        dhk.aam("sf_Force Small", 267);
        dhk.aam("sf_Force Small Negative", 268);
        dhk.aam("sf_Restart Timer Simple", 269);
        dhk.aam("sf_Timer Infinite", 270);
        dhk.aam("sf_Timer Performing", 271);
        dhk.aam("sf_Duration Medium Short", 272);
        dhk.aam("sf_Duration Medium Long", 273);
        dhk.aam("sf_Melee Critical Damage", 513);
        dhk.aam("sf_Melee Damage Magnitude", 514);
        dhk.aam("sf_Melee Proficiency", 515);
        dhk.aam("sf_Melee Restart Timer", 516);
        dhk.aam("sf_Melee Simple Attack Timer", 517);
        dhk.aam("sf_Melee Stamina Cost", 518);
        dhk.aam("sf_Melee Threat Check", 519);
        dhk.aam("sf_Melee Timer Attack", 520);
        dhk.aam("sf_Melee Timer Recovery", 521);
        dhk.aam("sf_Melee TimeStep Attack", 522);
        dhk.aam("sf_Melee Whirlwind Duration", 523);
        dhk.aam("sf_Natural Melee Magnitude", 524);
        dhk.aam("sf_Melee Whirlwind Blocking Timer Group", 525);
        dhk.aam("sf_Melee Monster Timer Attack", 526);
        dhk.aam("sf_Melee Power Attack Timer", 769);
        dhk.aam("sf_Melee Power Duration", 770);
        dhk.aam("sf_Melee Power Group Restart Timer", 771);
        dhk.aam("sf_Melee Power Magnitude", 772);
        dhk.aam("sf_Melee Power Mana Cost", 773);
        dhk.aam("sf_Melee Power Restart Timer", 774);
        dhk.aam("sf_Melee Power Stamina Cost", 775);
        dhk.aam("sf_Grenade Damage Magnitude", 1025);
        dhk.aam("sf_Grenade Proficiency", 1026);
        dhk.aam("sf_Grenade Restart Timer", 1027);
        dhk.aam("sf_Ranged Damage Magnitude", 1028);
        dhk.aam("sf_Ranged Proficiency", 1029);
        dhk.aam("sf_Ranged Restart Timer", 1030);
        dhk.aam("sf_Ranged Stamina Cost", 1031);
        dhk.aam("sf_Ranged Timer Attack", 1032);
        dhk.aam("sf_Ranged Timer Charging", 1033);
        dhk.aam("sf_Ranged Timer Recovery", 1034);
        dhk.aam("sf_Ranged TimeStep Attack", 1035);
        dhk.aam("sf_Throwing Damage Magnitude", 1036);
        dhk.aam("sf_Throwing Stamina Cost", 1037);
        dhk.aam("sf_Throwing Timer Attack", 1038);
        dhk.aam("sf_Throwing Blocking Timer", 1039);
        dhk.aam("sf_Spell Duration Linear", 1281);
        dhk.aam("sf_Spell Duration Standard", 1282);
        dhk.aam("sf_Spell Magnitude", 1283);
        dhk.aam("sf_Spell Mana Cost", 1284);
        dhk.aam("sf_Spell Proficiency", 1285);
        dhk.aam("sf_Spell Restart Timer", 1286);
        dhk.aam("sf_Spell Restart Timer Group", 1287);
        dhk.aam("sf_Spell Skill Check", 1288);
        dhk.aam("sf_Spell Stamina Cost", 1289);
        dhk.aam("sf_Spell Timer Blocking", 1290);
        dhk.aam("sf_Spell Timer Casting", 1291);
        dhk.aam("sf_Spell Timer Charging", 1292);
        dhk.aam("sf_Spell TimeStep Charging", 1293);
        dhk.aam("sf_Spell Magnitude Disencumbered", 1294);
        dhk.aam("sf_Spell Timer Charging Disencumbered", 1295);
        dhk.aam("sf_Spell TimeStep Charging Disencumbered", 1296);
        dhk.aam("sf_Spell Ray Blocking Timer", 1297);
        dhk.aam("sf_Spell Duration Linear Inverse", 1298);
        dhk.aam("sf_Crafting Skill Check", 1537);
        dhk.aam("sf_Crafting Timer", 1538);
        dhk.aam("sf_Harvesting Skill Check", 1539);
        dhk.aam("sf_Harvesting Stamina Cost", 1540);
        dhk.aam("sf_Harvesting Timer", 1541);
        dhk.aam("sf_Repairing Magnitude", 1542);
        dhk.aam("sf_Repairing Timer", 1543);
        dhk.aam("sf_Skinning Skill Check", 1544);
        dhk.aam("sf_Skinning Timer", 1545);
        dhk.aam("sf_Digging Timer", 1546);
        dhk.aam("sf_Gank Success Rate", 1793);
        dhk.aam("sf_Gank Timer Attack", 1794);
        dhk.aam("sf_Gank Timer Charging", 1795);
        dhk.aam("sf_Parry Stamina Loss", 1796);
        dhk.aam("sf_Revive Timer", 1797);
        dhk.aam("sf_Mugging Timer", 1798);
        dhk.aam("sf_Bindstone Recall Timer", 2049);
        dhk.aam("sf_Consume Blocking Timer", 2050);
        dhk.aam("sf_Consume Skill Timer", 2051);
        dhk.aam("sf_Disable Parry Duration", 2052);
        dhk.aam("sf_Drink Blocking Timer", 2053);
        dhk.aam("sf_Enchantment Timer", 2054);
        dhk.aam("sf_House Recall Timer", 2055);
        dhk.aam("sf_Jump Stamina Cost", 2056);
        dhk.aam("sf_Riding Stamina Loss", 2057);
        dhk.aam("sf_Sprint Stamina Loss", 2058);
        dhk.aam("sf_Stuck Timer", 2059);
        dhk.aam("sf_Summon Player Timer", 2060);
        dhk.aam("sf_Swim Fast Stamina Loss", 2061);
        dhk.aam("sf_Swim Slow Stamina Loss", 2062);
        dhk.aam("sf_Teleport Anchor Timer", 2063);
        dhk.aam("sf_Teleport Timer", 2064);
        dhk.aam("sf_Unspawn Timer", 2065);
        dhk.aam("sf_Fire Cannon Restart Timer", 2066);
        dhk.aam("sf_Digging Skill Check", 2067);
        dhk.aam("sf_Pray Timer", 2068);
        dhk.aam("sf_Fire Depth Charge Restart Timer", 2070);
        dhk.aam("sf_Read Skill Timer", 2071);
        dhk.aam("sf_Capital Recall Timer", 2072);
        dhk.aam("sf_Gem Enchanting Timer", 2073);
        dhk.aam("sf_Ranged Restart Timer Group", 1040);
    }

    private static float aaa(dhf dhf2, SFSkillConstants.RelationTypes relationTypes) {
        int n = dho.aaa(dhf2.aod(), relationTypes);
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("checkRelatedSkillExistence() Skill '" + dhf2.ioq() + "' doesn't have skillrelation " + String.valueOf(relationTypes)));
            return 0.0f;
        }
        if (dhf2.ioi().bzh(n)) {
            return 1.0f;
        }
        return 0.0f;
    }

    private static float aae(dhf dhf2, int n) {
        if (dhf2.ioi().bzh(n)) {
            return 1.0f;
        }
        return 0.0f;
    }

    private static boolean aeo(dhf dhf2) {
        if (dhf2.ioi() == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"checkSkillObject() SkillManager is null.");
            return false;
        }
        if (dhf2.ioi().isy() == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"checkSkillObject() SkillOwner is null.");
            return false;
        }
        return true;
    }

    private static float aep(dhf dhf2) {
        if (dhf2 instanceof SFActiveSkill) {
            deh deh2 = dhk.aak((SFActiveSkill)dhf2);
            if (deh2 == null) {
                nhv.aav((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDifficulty() RecipeCrafting is null for skill '" + dhf2.ioq() + "'"));
                return 0.0f;
            }
            return deh2.ify();
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDifficulty() Skill '" + dhf2.ioq() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float aeq(dhf dhf2) {
        if (dhf2 instanceof SFActiveSkill) {
            deh deh2 = dhk.aak((SFActiveSkill)dhf2);
            if (deh2 == null) {
                nhv.aav((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDurationMultiplier() RecipeCrafting is null for skill '" + dhf2.ioq() + "'"));
                return 0.0f;
            }
            return deh2.ifz();
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("getCraftingRecipeDurationMultiplier() Skill '" + dhf2.ioq() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float aer(dhf dhf2) {
        if (dhf2 instanceof SFActiveSkill) {
            deh deh2 = dhk.aak((SFActiveSkill)dhf2);
            if (deh2 == null) {
                nhv.aav((int)5, (String)"SFSkillFunction", (String)("getCraftingSkillLevel(1) RecipeCrafting is null for skill '" + dhf2.ioq() + "'"));
                return 0.0f;
            }
            return dhc.aaa((SFActiveSkill)dhf2, deh2);
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("getCraftingSkillLevel(1) Skill '" + dhf2.ioq() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float aaq(dhf dhf2, deh deh2) {
        assert (deh2 != null);
        if (dhf2 instanceof SFActiveSkill) {
            return dhc.aaa((SFActiveSkill)dhf2, deh2);
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("getCraftingSkillLevel(2) Skill '" + dhf2.ioq() + "' is not an activeskill."));
        return 0.0f;
    }

    private static float aaa(dhf dhf2, SFSkillExtension.ExtensionType extensionType) {
        assert (extensionType != null);
        if (!dhf2.ioi().isy().haf().aad(extensionType)) {
            return 0.0f;
        }
        switch (dhl.wrv[extensionType.ordinal()]) {
            case 1: {
                return 1.0f;
            }
            case 2: {
                return 0.75f;
            }
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("getExtensionValue() Invalid extensiontype provided: " + String.valueOf(extensionType)));
        return 0.0f;
    }

    private static float aes(dhf dhf2) {
        Object object;
        if (!dhf2.ioi().isy().dph()) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"getGunReloadTime() SkillOwner is not player.");
            return 0.0f;
        }
        int n = 0;
        if (dhf2.ioy()) {
            object = (cud)dhf2.ioi().isy().hap();
            if (!object.hdr() && !object.hds()) {
                nhv.aav((int)5, (String)"SFSkillFunction", (String)"getGunReloadTime() SkillOwner is not controlling a gun or a guntank.");
                return 0.0f;
            }
            n = object.hdz();
        } else {
            object = (cuc)dhf2.ioi().isy().hap();
            if (!object.hdr() && !object.hds()) {
                nhv.aav((int)5, (String)"SFSkillFunction", (String)"getGunReloadTime() SkillOwner is not controlling a gun or a guntank.");
                return 0.0f;
            }
            n = object.hdx();
        }
        object = (cks)SFGamelogicInfo.scj().get(n);
        if (object == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("getGunReloadTime() Could not find cannoninfo for '" + ResourceTree.dww(n) + "'"));
            assert (false);
            return 0.0f;
        }
        return object.ggg();
    }

    private static float aaa(float f, float f2, boolean bl) {
        if (f >= f2) {
            return f;
        }
        return f2;
    }

    private static float aab(float f, float f2, boolean bl) {
        if (f <= f2) {
            return f;
        }
        return f2;
    }

    private static float aet(dhf dhf2) {
        float f = dhf2.ioo();
        if (f < 1.0f || f > 100.0f) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"getPowerGroupValue() SkillLevel is invalid.");
            return 0.0f;
        }
        if (f < 20.0f) {
            return 0.0f;
        }
        if (f < 40.0f) {
            return 1.0f;
        }
        if (f < 60.0f) {
            return 2.0f;
        }
        if (f < 80.0f) {
            return 3.0f;
        }
        if (dhf2.ioi().isy().dpd()) {
            return 18.0f;
        }
        return 3.25f;
    }

    private static deh aak(SFActiveSkill sFActiveSkill) {
        dml dml2 = sFActiveSkill.imd();
        if (dml2.xep <= 0) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("getRecipeCrafting() CraftingResourceType is not set in skill '" + sFActiveSkill.ioq() + "'"));
            return null;
        }
        int n = dml2.xep;
        deh deh2 = dhc.aeb(sFActiveSkill.aod(), n);
        if (deh2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("getRecipeCrafting() No RecipeCrafting found for resource '" + ResourceTree.dww(n) + "'"));
            return null;
        }
        return deh2;
    }

    private static dhf aab(dhf dhf2, SFSkillConstants.RelationTypes relationTypes) {
        int n = dho.aaa(dhf2.aod(), relationTypes);
        if (n > 0) {
            return dhf2.ioi().bzj(n);
        }
        return null;
    }

    private static float aac(dhf dhf2, SFSkillConstants.RelationTypes relationTypes) {
        if (dhf2 instanceof SFActiveSkill && ((SFActiveSkill)dhf2).ils()) {
            return 100.0f;
        }
        dhf dhf3 = dhk.aab(dhf2, relationTypes);
        if (dhf3 == null) {
            if (SFSkillConstants.RelationTypes.isImportantRelation((SFSkillConstants.RelationTypes)relationTypes)) {
                // empty if block
            }
            return 0.0f;
        }
        return dhf3.ioo();
    }

    private static float aad(dhf dhf2, SFSkillConstants.RelationTypes relationTypes) {
        if (dhf2 instanceof SFActiveSkill && ((SFActiveSkill)dhf2).ils()) {
            return 100.0f;
        }
        dhf dhf3 = dhk.aab(dhf2, relationTypes);
        if (dhf3 == null) {
            if (SFSkillConstants.RelationTypes.isImportantRelation((SFSkillConstants.RelationTypes)relationTypes)) {
                // empty if block
            }
            return 0.0f;
        }
        if (SFSkillConstants.bwv(dhf2.SkillType)) {
            return 0.0f;
        }
        return dhf3.ioo();
    }

    private static float aaa(dhf dhf2, SFSkillConstants.RelationTypes relationTypes, int n) {
        dhf dhf3 = dhk.aab(dhf2, relationTypes);
        if (dhf3 == null) {
            if (SFSkillConstants.RelationTypes.isImportantRelation((SFSkillConstants.RelationTypes)relationTypes)) {
                nhv.aav((int)5, (String)"SFSkillFunction", (String)("getRelatedSkillProperty() RelatedSkill '" + relationTypes.name() + "' was not found for skill '" + dhf2.ioq() + "'"));
            }
            return 0.0f;
        }
        return dhf3.bwk(n);
    }

    public static float aaa(dhf dhf2, SFSkillFunctionConstants.SpecialCheckTypes specialCheckTypes) {
        switch (dhl.wrw[specialCheckTypes.ordinal()]) {
            case 1: {
                return dhk.aes(dhf2);
            }
            case 2: {
                return dhk.aeu(dhf2);
            }
            case 3: {
                return dhk.aev(dhf2);
            }
            case 4: {
                if (dhf2 instanceof djy) {
                    return dhk.aaa((djy)dhf2);
                }
                nhv.aav((int)5, (String)"SFSkillFunction", (String)"getSpecialCheckValue() Skill is not a containerskill.");
                nhv.aav((int)5, (String)"SFSkillFunction", (String)("getSpecialCheckValue() " + dhf2.toString()));
                assert (false);
                return 0.0f;
            }
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("getSpecialCheckValue() Invalid specialchecktype provided: " + String.valueOf(specialCheckTypes)));
        return 0.0f;
    }

    private static float aaa(dhf dhf2, int n, SFSkillConstants.TimeStepListTypes timeStepListTypes, boolean bl) {
        float f = dhk.aad(dhf2, n);
        if (bl || dhk.bhl(n)) {
            // empty if block
        }
        return dho.aaa(timeStepListTypes, f);
    }

    private static float aeu(dhf dhf2) {
        return dhf2.ioi().isy().haw();
    }

    private static float aev(dhf dhf2) {
        int n = ((SFActiveSkill)dhf2).imd().TargetResourceType;
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("getUnspawnTimerLength() InputParams.TargetResourceType is invalid for skill '" + dhf2.ioq() + "'"));
            return 0.0f;
        }
        return SFResourceConstants.bsv((int)n);
    }

    private static float aaf(dhf dhf2, int n) {
        float f = 1.0f;
        if (!(dhf2 instanceof djy)) {
            return f;
        }
        djy djy2 = (djy)dhf2;
        int n2 = djy2.ivl();
        dmi dmi2 = dhf2.ioi().isy().biu(n2);
        if (dmi2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("getArmorInfoCachePropertyValue() no armorInfoCache mapped to sessionID " + n2));
            return f;
        }
        return dmi2.afd(n, dhf2.aod());
    }

    private static float aag(dhf dhf2, int n) {
        assert (dhf2.ioy());
        if (dhf2 instanceof djy) {
            djy djy2 = (djy)dhf2;
            int n2 = djy2.ivl();
            doj doj2 = dhf2.ioi().isy().bit(n2);
            if (doj2 == null) {
                nhv.aav((int)5, (String)"SFSkillFunction", (String)("getWeaponInfoCachePropertyValue() No weaponinfocache mapped to sessionID " + n2));
                return 0.0f;
            }
            return doj2.bwk(n);
        }
        nhv.aav((int)5, (String)"SFSkillFunction", (String)"getWeaponInfoCachePropertyValue() Skill is not a containerskill.");
        nhv.aav((int)5, (String)"SFSkillFunction", (String)("getWeaponInfoCachePropertyValue() " + dhf2.toString()));
        assert (false);
        return 0.0f;
    }

    private static float aah(dhf dhf2, int n) {
        doi doi2 = dhf2.ioi().isy().haf();
        if (doi2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"getWeaponInfoPropertyValue() WeaponInfo object returned is null.");
            return 0.0f;
        }
        return doi2.bwk(n);
    }

    private static float aaa(djy djy2) {
        int n = djy2.ivl();
        doj doj2 = djy2.ioi().isy().bit(n);
        if (doj2 == null) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("getWeaponMagnitudeModifier() No weaponinfocache mapped to sessionID " + n));
            return 0.0f;
        }
        return dho.aen(doj2.gdu, djy2.aod());
    }

    private static float aaa(dhf dhf2, int n, float f, boolean bl) {
        if (kps.adz(dhf2.aod(), n)) {
            return f;
        }
        return 0.0f;
    }

    private static boolean bhl(int n) {
        return dhk.aeh(0, n);
    }

    private static boolean aeh(int n, int n2) {
        dng dng2 = dho.aej(n, n2);
        if (dng2 == null) {
            return false;
        }
        return dng2.quf;
    }

    private static void aam(String string, int n) {
        assert (string != null);
        assert (n > 0);
        int n2 = SFSkillFunctionConstants.aqz((String)string);
        if (n2 != n) {
            nhv.aav((int)5, (String)"SFSkillFunction", (String)("validateSkillFunction() SkillFunctionName '" + string + "' has changed."));
            nhv.aav((int)5, (String)"SFSkillFunction", (String)"validateSkillFunction() SkillFunctions must be regenerated.");
            assert (false);
        }
    }

    public static float aau(float f, float f2) {
        float f3 = 0.02f;
        if (f < 20.0f) {
            f2 -= f2 * (f3 * 5.0f);
        } else if (f < 40.0f) {
            f2 -= f2 * (f3 * 4.0f);
        } else if (f < 60.0f) {
            f2 -= f2 * (f3 * 3.0f);
        } else if (f < 80.0f) {
            f2 -= f2 * (f3 * 2.0f);
        } else if (f < 100.0f) {
            f2 -= f2 * f3;
        }
        return f2;
    }
}

