// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

final class rxd {
    private static final String csvd = "desc_level_";
    private static final String csve = "desc_level_group_harvesting";
    private static final String csvf = "desc_level_group_harvesting_mastery";
    private static final String csvg = "desc_level_group_crafting";
    private static final String csvh = "desc_level_group_crafting_mastery";
    private static final String csvi = "desc_level_group_magic_school";
    private static final String csvj = "desc_level_group_intensify";
    private static final String csvk = "desc_level_group_durable";
    private static final String csvl = "desc_level_group_mana_efficiency";
    private static final String csvm = "desc_level_group_quicken";
    private static final String csvn = "(composed per spell)";
    private static final String csvo = "desc_level_group_weapon";
    private static final String csvp = "desc_level_group_weapon_special";
    private static final String csvq = "desc_level_group_disabling_blow";
    private static final String csvr = " Mastery";
    private static final String csvs = "s_Intensify_";
    private static final String csvt = "s_Durable Spells_";
    private static final String csvu = "s_Mana Efficiency_";
    private static final String csvv = "s_Quicken Spells_";
    private static final String csvw = "s_Disabling Blow_";
    private static final String[] csvx = new String[]{"s_Power Attack_", "s_Knockback_", "s_Whirlwind Attack_", "s_Seize_", "s_Disabling Blow_"};
    private static final Set csvy = new HashSet<String>(Arrays.asList("s_Knockback_Axe", "s_Whirlwind Attack_Greatsword", "s_Whirlwind Attack_Sithra", "s_Seize_Sithras"));
    private static final Set csvz = new HashSet<String>(Arrays.asList("s_Disabling Shot", "s_Disabling Bolt"));
    private static final Set cswa = new HashSet<String>(Arrays.asList("s_Repair", "s_Dyeing", "s_Enchantment", "s_Schematics", "s_Alfar Intellect", "s_Dwarven Steelmaster"));
    private static final String cswb = "s_Industry";
    private static final String cswc = "s_Parry";
    private static final String cswd = "s_Digging";
    private static final String cswe = "s_Skinning";
    private static final float cswf = 0.01f;

    private rxd() {
    }

    private static SFListItemTree yaq() {
        return SFGamelogicInfo.sbz();
    }

    static String aat(SFAbilityEntry sFAbilityEntry) {
        if (sFAbilityEntry == null || sFAbilityEntry.cezr == null) {
            return null;
        }
        return rxd.yaq().dww(SFGuiItemClass.cxg(sFAbilityEntry.cezr.Type));
    }

    private static int aaz(SFAbilityEntry sFAbilityEntry) {
        return SFGuiItemClass.cxg(sFAbilityEntry.cezr.Type);
    }

    private static boolean aqt(int n, int n2) {
        return n2 > 0 && rxd.yaq().aak(n, n2, false);
    }

    private static boolean fnr(int n) {
        return n > 0 && (n == SFSkillConstants.vzg || n == SFSkillConstants.vzi || n == SFSkillConstants.vzm || n == SFSkillConstants.vzo || n == SFSkillConstants.vzq || n == SFSkillConstants.vzs || n == SFSkillConstants.vzw || n == SFSkillConstants.vzz || n == SFSkillConstants.waa);
    }

    private static boolean cpa(String string) {
        for (int i = 0; i < csvx.length; ++i) {
            if (!string.startsWith(csvx[i])) continue;
            return true;
        }
        return false;
    }

    private static boolean fns(int n) {
        return rxd.aqt(n, SFSkillConstants.wdf);
    }

    static boolean aba(SFAbilityEntry sFAbilityEntry) {
        if (sFAbilityEntry == null || sFAbilityEntry.cezr == null) {
            return false;
        }
        int n = rxd.aaz(sFAbilityEntry);
        return rxd.aqt(n, SFSkillConstants.wdc) && !rxd.fns(n);
    }

    private static String adi(int n, String string) {
        if (rxd.fns(n)) {
            return string.endsWith(csvr) ? csvf : csve;
        }
        if (rxd.aqt(n, SFSkillConstants.wdc)) {
            if (cswa.contains(string)) {
                return null;
            }
            return string.endsWith(csvr) ? csvh : csvg;
        }
        if (rxd.aqt(n, SFSkillConstants.waz)) {
            if (string.startsWith(csvs)) {
                return csvj;
            }
            if (string.startsWith(csvt)) {
                return csvk;
            }
            if (string.startsWith(csvu)) {
                return csvl;
            }
            if (string.startsWith(csvv)) {
                return csvm;
            }
            return csvi;
        }
        if (rxd.aqt(n, SFSkillConstants.wdl)) {
            if (string.startsWith("s_Proc ")) {
                return null;
            }
            return csvn;
        }
        if (rxd.aqt(n, SFSkillConstants.wap)) {
            if (string.startsWith(csvw)) {
                return csvq;
            }
            if (rxd.cpa(string)) {
                return csvp;
            }
            if (rxd.fnr(n)) {
                return csvo;
            }
        }
        return null;
    }

    private static String cpb(String string) {
        String string2 = ntu.bus(string);
        return string2 == null || string2.trim().length() == 0 ? null : string2;
    }

    static String abb(SFAbilityEntry sFAbilityEntry) {
        String string = rxd.aat(sFAbilityEntry);
        if (string == null) {
            return "";
        }
        String string2 = rxd.cpb(csvd + string);
        if (string2 != null) {
            return string2;
        }
        String string3 = rxd.adi(rxd.aaz(sFAbilityEntry), string);
        if (string3 == null) {
            return "";
        }
        if (csvn.equals(string3)) {
            return rxd.aac(sFAbilityEntry, rxd.aaz(sFAbilityEntry));
        }
        String string4 = rxd.cpb(string3);
        return string4 == null ? "" : string4;
    }

    private static String aac(SFAbilityEntry sFAbilityEntry, int n) {
        nlg nlg2;
        ArrayList<nlg> arrayList = new ArrayList<nlg>();
        if (sFAbilityEntry.cezz.contains("Damage")) {
            arrayList.add(nfb.cxos);
        }
        if (sFAbilityEntry.cezz.contains("Leech")) {
            arrayList.add(nfb.cxov);
        } else if (sFAbilityEntry.cezz.contains("Transfer")) {
            arrayList.add(nfb.cxou);
        } else if (sFAbilityEntry.cezz.contains("Heal")) {
            arrayList.add(nfb.cxot);
        }
        if (sFAbilityEntry.cezz.contains("Buff") || sFAbilityEntry.cezz.contains("Debuff") || sFAbilityEntry.cezz.contains("Blind")) {
            arrayList.add(nfb.cxow);
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (!arrayList.isEmpty()) {
            stringBuilder.append(nfb.cxop.aad(new nly(rxd.aiy(arrayList))).fjh());
        }
        if ((nlg2 = rxd.fnt(n)) != null) {
            nhl nhl2 = arrayList.isEmpty() ? nfb.cxoy : nfb.cxox;
            rxd.aag(stringBuilder, nhl2.aad(nlg2).fjh());
        }
        if (sFAbilityEntry.cfab.contains("AOE")) {
            rxd.aag(stringBuilder, nfb.cxoz.fjh());
        }
        return stringBuilder.toString();
    }

    private static void aag(StringBuilder stringBuilder, String string) {
        if (stringBuilder.length() > 0) {
            stringBuilder.append(' ');
        }
        stringBuilder.append(string);
    }

    private static String aiy(List list) {
        String string = ((nlg)list.get(list.size() - 1)).fjh();
        if (list.size() >= 2) {
            string = nfb.cxoq.aad((nlg)list.get(list.size() - 2), new nly(string)).fjh();
        }
        for (int i = list.size() - 3; i >= 0; --i) {
            string = nfb.cxor.aad((nlg)list.get(i), new nly(string)).fjh();
        }
        return string;
    }

    private static nlg fnt(int n) {
        ngx ngx2 = rxd.yaq().dxj(n);
        if (!(ngx2 instanceof njq)) {
            return null;
        }
        njq njq2 = (njq)ngx2;
        dmy dmy2 = njq2.dyf(3);
        if (dmy2 == null) {
            dmy2 = njq2.dyf(1);
        }
        if (dmy2 == null) {
            return null;
        }
        switch (dmy2.AttributeType) {
            case 576: {
                return nfb.cxpa;
            }
            case 560: {
                return nfb.cxpb;
            }
            case 592: {
                return nfb.cxpc;
            }
            case 544: {
                return nfb.cxpd;
            }
            case 528: {
                return nfb.cxpe;
            }
        }
        return null;
    }

    static boolean abc(SFAbilityEntry sFAbilityEntry) {
        String string = rxd.aat(sFAbilityEntry);
        if (string == null) {
            return false;
        }
        int n = rxd.aaz(sFAbilityEntry);
        if (rxd.adj(n, string)) {
            return true;
        }
        if (rxd.aqt(n, SFSkillConstants.wap) && rxd.cpa(string)) {
            return !csvy.contains(string);
        }
        if (rxd.aqt(n, SFSkillConstants.wdl) && !string.startsWith("s_Proc ")) {
            return sFAbilityEntry.cfab.contains("AOE");
        }
        return false;
    }

    private static boolean adj(int n, String string) {
        return csvz.contains(string) || rxd.aqt(n, SFSkillConstants.wap) && string.startsWith(csvw);
    }

    static String abd(SFAbilityEntry sFAbilityEntry) {
        String string = rxd.aat(sFAbilityEntry);
        if (string == null) {
            return "";
        }
        int n = rxd.aaz(sFAbilityEntry);
        try {
            if (rxd.adj(n, string)) {
                return rxd.abe(sFAbilityEntry);
            }
            if (rxd.fns(n)) {
                if (cswd.equals(string)) {
                    return rxd.abf(sFAbilityEntry);
                }
                if (cswe.equals(string)) {
                    return "";
                }
                return rxd.cpd(string);
            }
            if (cswb.equals(string)) {
                return rxd.abh(sFAbilityEntry);
            }
            if (cswc.equals(string)) {
                return rxd.abg(sFAbilityEntry);
            }
            if (rxd.aqt(n, SFSkillConstants.waz)) {
                if (string.startsWith(csvu)) {
                    return rxd.abi(sFAbilityEntry);
                }
                if (string.startsWith(csvt)) {
                    return rxd.abj(sFAbilityEntry);
                }
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFSkillLevelEffects", "liveLine() failed for " + string + ": " + String.valueOf(throwable));
        }
        return "";
    }

    private static dhf fnu(int n) {
        if (n <= 0) {
            return null;
        }
        hsa hsa2 = hsa.cxo(n);
        if (hsa2 == null) {
            return null;
        }
        hsf hsf2 = SFGuiManagerDarkfall.aoff.aofz.aag(hsa2);
        return hsf2 == null ? null : hsf2.mkl();
    }

    private static int cpc(String string) {
        return rxd.yaq().arm(string);
    }

    private static String abe(SFAbilityEntry sFAbilityEntry) {
        dhf dhf2 = rxd.fnu(rxd.aaz(sFAbilityEntry));
        if (dhf2 == null) {
            return "";
        }
        float f = dhk.aad(dhf2, 2052);
        float f2 = dhf2.ioo();
        float f3 = dhk.aau(f2, 1.0f);
        if (f <= 0.0f || f3 <= 0.0f) {
            return "";
        }
        nlg nlg2 = nfb.cxok;
        if (f2 >= 100.0f) {
            return rxd.aab(nlg2, rxd.bgs(f));
        }
        float f4 = SFSkillConstants.aky(f2);
        float f5 = f / f3 * dhk.aau(f4, 1.0f);
        return rxd.aaa(nfb.cxoe, nlg2, rxd.bgs(f), f4, rxd.bgs(f5));
    }

    private static float bgn(float f) {
        return 3.0f - 1.0f * (f / 100.0f);
    }

    private static String cpd(String string) {
        float f;
        Object object = string.endsWith(csvr) ? string : string + csvr;
        String string2 = ((String)object).substring(0, ((String)object).length() - csvr.length());
        int n = rxd.cpc((String)object);
        if (n <= 0) {
            return "";
        }
        dhf dhf2 = rxd.fnu(n);
        float f2 = dhf2 == null ? 0.0f : dhf2.ioo();
        float f3 = rxd.bgn(f2);
        dhf dhf3 = rxd.fnu(rxd.cpc(string2));
        if (dhf3 != null && Math.abs((f = dhk.aad(dhf3, 1541)) - f3) > 0.01f) {
            return "";
        }
        nlg nlg2 = nfb.cxoi;
        if (f2 >= 100.0f) {
            return rxd.aab(nlg2, rxd.bgs(f3));
        }
        return rxd.aaa(nfb.cxof, nlg2, rxd.bgs(f3), 100.0f, rxd.bgs(rxd.bgn(100.0f)));
    }

    private static float bgo(float f) {
        return 3.0f + (100.0f - f) / 100.0f * 3.0f;
    }

    private static String abf(SFAbilityEntry sFAbilityEntry) {
        dhf dhf2 = rxd.fnu(rxd.aaz(sFAbilityEntry));
        if (dhf2 == null) {
            return "";
        }
        float f = dhk.aad(dhf2, 1540);
        float f2 = dhf2.cce();
        float f3 = rxd.bgo(f2);
        if (f <= 0.0f || f3 <= 0.0f) {
            return "";
        }
        nlg nlg2 = nfb.cxoj;
        if (f2 >= 100.0f) {
            return rxd.aab(nlg2, rxd.bgt(f));
        }
        return rxd.aaa(nfb.cxoe, nlg2, rxd.bgt(f), 100.0f, rxd.bgt(f / f3 * rxd.bgo(100.0f)));
    }

    private static float bgp(float f) {
        return 2.4f - 1.1f * f / 100.0f;
    }

    private static String abg(SFAbilityEntry sFAbilityEntry) {
        dhf dhf2 = rxd.fnu(rxd.aaz(sFAbilityEntry));
        if (dhf2 == null) {
            return "";
        }
        float f = dhk.aad(dhf2, 1796);
        float f2 = dhf2.ioo();
        float f3 = rxd.bgp(f2);
        if (f <= 0.0f || f3 <= 0.0f) {
            return "";
        }
        nlg nlg2 = nfb.cxom;
        if (f2 >= 100.0f) {
            return rxd.aab(nlg2, rxd.bgt(f));
        }
        return rxd.aaa(nfb.cxoe, nlg2, rxd.bgt(f), 100.0f, rxd.bgt(f / f3 * rxd.bgp(100.0f)));
    }

    private static float bgq(float f) {
        return 1.0f - 0.33f * f / 100.0f;
    }

    private static String abh(SFAbilityEntry sFAbilityEntry) {
        float f = (float)sFAbilityEntry.cfaf;
        nlg nlg2 = nfb.cxol;
        if (f >= 100.0f) {
            return rxd.aab(nlg2, rxd.bgu(rxd.bgq(f)));
        }
        return rxd.aaa(nfb.cxoe, nlg2, rxd.bgu(rxd.bgq(f)), 100.0f, rxd.bgu(rxd.bgq(100.0f)));
    }

    private static float acw(float f, float f2) {
        float f3 = 1.0f + f2;
        if (f3 <= 0.0f) {
            return 1.0f - 0.25f * f / 100.0f;
        }
        return (f3 - 0.25f * f / 100.0f) / f3;
    }

    private static float yar() {
        for (hsf hsf2 : nle.aaa(SFGuiManagerDarkfall.aoff.aofz.aumq.mmo(), hsf.class)) {
            dhf dhf2 = hsf2.mkl();
            if (dhf2 == null || dhf2.ioi() == null || dhf2.ioi().isy() == null) continue;
            return dhf2.ioi().isy().gvx().adf(496);
        }
        return 0.0f;
    }

    private static String abi(SFAbilityEntry sFAbilityEntry) {
        float f = (float)sFAbilityEntry.cfaf;
        float f2 = rxd.yar();
        nlg nlg2 = nfb.cxon;
        if (f >= 100.0f) {
            return rxd.aab(nlg2, rxd.bgu(rxd.acw(f, f2)));
        }
        return rxd.aaa(nfb.cxoe, nlg2, rxd.bgu(rxd.acw(f, f2)), 100.0f, rxd.bgu(rxd.acw(100.0f, f2)));
    }

    private static float bgr(float f) {
        return 1.0f + 0.25f * f / 100.0f;
    }

    private static String abj(SFAbilityEntry sFAbilityEntry) {
        float f = (float)sFAbilityEntry.cfaf;
        nlg nlg2 = nfb.cxoo;
        if (f >= 100.0f) {
            return rxd.aab(nlg2, rxd.bgu(rxd.bgr(f)));
        }
        return rxd.aaa(nfb.cxoe, nlg2, rxd.bgu(rxd.bgr(f)), 100.0f, rxd.bgu(rxd.bgr(100.0f)));
    }

    private static String aaa(nhl nhl2, nlg nlg2, String string, float f, String string2) {
        return nhl2.aad(nlg2, new nly(string), new nly(String.valueOf(Math.round(f))), new nly(string2)).fjh();
    }

    private static String aab(nlg nlg2, String string) {
        return nfb.cxog.aad(nlg2, new nly(string)).fjh();
    }

    private static String bgs(float f) {
        return nfb.cxoh.aad(new nly(rxd.bgt(f))).fjh();
    }

    private static String bgt(float f) {
        return String.format(Locale.ROOT, "%.1f", Float.valueOf(f));
    }

    private static String bgu(float f) {
        return "x" + String.format(Locale.ROOT, "%.2f", Float.valueOf(f));
    }
}

