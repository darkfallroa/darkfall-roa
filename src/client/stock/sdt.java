// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class sdt {
    private static final int cuuv = 300;
    private static final int cuuw = 10;
    private static final int cuux = 6;
    private static final int cuuy = 6;
    private static final int cuuz = 2;
    private static final int cuva = 16;
    private static final SFColorRGBA cuvb = sjj.cwby;
    private static final SFColorRGBA cuvc = sjj.cwbt;
    private static final SFColorRGBA cuvd = sjj.cwbv;
    private static final SFColorRGBA cuve = sjj.cwcd;
    private static final SFColorRGBA cuvf = sjj.cwca;
    private static final SFColorRGBA cuvg = sjj.cwce;
    private static final Set cuvh = new HashSet<String>(Arrays.asList("AOE", "Bolt", "Channel", "Field", "Ray"));
    private static final Set cuvi = new HashSet<String>(Arrays.asList("Health", "Stamina", "Mana"));
    private static final int cuvj = 3;
    private static final List cuvk = Arrays.asList("Transfer", "Leech", "Heal", "Damage", "Disable", "Blind", "Kinetics", "Debuff", "Buff", "Defense", "Recall", "Misc");
    private static final List cuvl = Arrays.asList("Self", "Other");
    private static final List cuvm = Arrays.asList("AOE", "Bolt", "Ray", "Field", "Channel");

    private sdt() {
    }

    public static SFComponent aaa(SFGuiDarkfall sFGuiDarkfall, hsa hsa2, String string) {
        Object object;
        Object object2;
        int n;
        Object object3;
        ArrayList arrayList;
        qlo qlo2;
        String string2;
        String string3;
        hsf hsf2 = sFGuiDarkfall.mfz().aofz.aag(hsa2);
        dhf dhf2 = hsf2 == null ? null : hsf2.mkl();
        kuh kuh2 = new kuh(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(320, 10), sFGuiDarkfall.axbw.axhp);
        int n2 = 10;
        kbp kbp2 = sFGuiDarkfall.awtk.awiq;
        kbp kbp3 = sFGuiDarkfall.awtk.awim;
        String string4 = hsf2 == null ? null : nfb.cxnv.aad(new nly(String.valueOf((int)hsf2.mkp()))).fjh();
        int n3 = 0;
        int n4 = 0;
        if (string4 != null) {
            SFSize sFSize = sFGuiDarkfall.aaa(kbp3, string4);
            n3 = sFSize.W + 12;
            n4 = sFSize.H + 4;
        }
        int n5 = sFGuiDarkfall.aaa((kbp)kbp2, (String)"Ag").H;
        int n6 = Math.max(n5, n4);
        int n7 = 300 - (n3 > 0 ? n3 + 6 : 0);
        kuh2.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n2 + (n6 - n5) / 2), new SFSize(n7, n5), new kxa(kbp2, cuvb, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), hsa2.miq().fjh()));
        if (string4 != null) {
            sdt.aaa(sFGuiDarkfall, kuh2, 310 - n3, n2 + (n6 - n4) / 2, n3, n4, kbp3, string4);
        }
        sdt.aaa(sFGuiDarkfall, kuh2, 10, n2 += n6 + 4, 300, 1, cuvc);
        n2 += 7;
        String string5 = string3 = hsa2.mir() == null ? "" : hsa2.mir().fjh();
        if (string3 != null && string3.trim().length() > 0) {
            n2 = sdt.aaa(sFGuiDarkfall, kuh2, n2, sdt.aab(sFGuiDarkfall, string3.trim()), sFGuiDarkfall.awtk.awin, cuvf) + 6;
        }
        if ((string2 = sdt.fpj(hsa2.Type)).length() > 0) {
            int n8 = sFGuiDarkfall.aaa((kbp)kbp3, (String)string2).H;
            kuh2.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n2), new SFSize(300, n8), new kxa(kbp3, cuve, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), string2));
            n2 += n8 + 6;
        }
        if ((qlo2 = (qlo)qlo.vbh().get(hsa2.Type)) != null && qlo2.cfqr && !qlo2.cfqq.isEmpty()) {
            arrayList = new ArrayList(qlo2.cfqq);
            Collections.sort(arrayList);
            object3 = nfb.cxnz.aad(new nly(sdt.aaj(arrayList, ", "))).fjh();
            n = sFGuiDarkfall.aaa((kbp)kbp3, (String)object3).H;
            kuh2.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(10, n2), new SFSize(300, n), new kxa(kbp3, cuvg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), (String)object3));
            n2 += n + 6;
        }
        arrayList = new ArrayList();
        object3 = new ArrayList();
        sdt.aaa(sFGuiDarkfall, dhf2, arrayList, object3);
        if (!arrayList.isEmpty()) {
            n2 = sdt.aaa(sFGuiDarkfall, kuh2, n2, sdt.aaj(arrayList, "   "), kbp3, cuvf) + 6;
        }
        n = 0;
        int n9 = 10;
        Object object4 = object3.iterator();
        while (object4.hasNext()) {
            object2 = (aym)object4.next();
            try {
                Object object5;
                object = SFGamelogicInfo.sby().brf(((aym)object2).cgl());
                if (!(object instanceof njb)) continue;
                njb njb2 = (njb)object;
                nkh nkh2 = sdt.aaa(sFGuiDarkfall, njb2);
                String string6 = "x" + ((aym)object2).cgh();
                int n10 = n9;
                if (nkh2 != null) {
                    object5 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n9, n2), new SFSize(16, 16), nkh2);
                    if (nkh2.btxx != null && nkh2.btxx.W > 0 && nkh2.btxx.H > 0) {
                        ((kvo)object5).abi(16.0f / (float)nkh2.btxx.W, 16.0f / (float)nkh2.btxx.H);
                    }
                    kuh2.aal((SFComponent)object5);
                    n10 = n9 + 16 + 2;
                } else {
                    string6 = njb2.getDisplayName() + " " + string6;
                }
                object5 = sFGuiDarkfall.aaa(kbp3, string6);
                kuh2.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(n10, n2), new SFSize(((SFSize)object5).W + 2, 16), new kxa(kbp3, cuvg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), string6));
                n9 = n10 + ((SFSize)object5).W + 10;
                n = 16;
            }
            catch (Throwable throwable) {
                nhv.aav(5, "SFComponentTooltipSkillCard", "reagent " + ((aym)object2).cgl() + " failed: " + String.valueOf(throwable));
            }
        }
        if (string != null && string.length() > 0) {
            object4 = sFGuiDarkfall.aaa(kbp3, string);
            kuh2.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(310 - ((SFSize)object4).W, n2), new SFSize(((SFSize)object4).W, Math.max(((SFSize)object4).H, n)), new kxa(kbp3, cuvg, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE), string));
            n = Math.max(n, ((SFSize)object4).H);
        }
        if (n > 0) {
            n2 += n + 6;
        }
        object4 = new SFSize(320, n2 - 6 + 10);
        kuh2.aak((SFSize)object4);
        object2 = sFGuiDarkfall.axcv;
        object = new jzp((jzh)sFGuiDarkfall, null, SFPoint.ZERO, ((SFSize)object4).aau(((jzr)object2).axdw.axud.piq()), (jzr)object2, new jzq(true));
        ((kdw)object).aaz(kuh2);
        return object;
    }

    private static nkh aaa(SFGuiDarkfall sFGuiDarkfall, njb njb2) {
        htr[] htrArray;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree.aae(njb2)) {
            return njb2.fja();
        }
        SFManagerForCharacter sFManagerForCharacter = sFGuiDarkfall.mfz().aofz;
        for (htr htr2 : htrArray = new htr[]{sFManagerForCharacter.aums, sFManagerForCharacter.aumq}) {
            if (htr2 == null) continue;
            for (hrv hrv2 : htr2.mmo()) {
                ngx ngx2;
                if (hrv2 == null || hrv2.aobs == null || !sFListItemTree.adz(hrv2.aobs.Type, njb2.getType()) || !((ngx2 = sFListItemTree.dxj(hrv2.aobs.Type)) instanceof njb) || ((njb)ngx2).fja() == null) continue;
                return ((njb)ngx2).fja();
            }
        }
        return null;
    }

    private static void aaa(SFGuiDarkfall sFGuiDarkfall, dhf dhf2, List list, List list2) {
        float f;
        if (!(dhf2 instanceof SFActiveSkill)) {
            return;
        }
        SFActiveSkill sFActiveSkill = (SFActiveSkill)dhf2;
        for (Map.Entry axnArray : sdt.afg(dhf2).entrySet()) {
            nhi nhi2 = "Health".equals(axnArray.getKey()) ? nfb.cxnw : ("Stamina".equals(axnArray.getKey()) ? nfb.cxnx : nfb.cxny);
            list.add(sdt.aaa(sFGuiDarkfall, (String)axnArray.getKey(), nhi2.aad(new nly(sdt.bhd(((Float)axnArray.getValue()).floatValue()))).fjh()));
        }
        try {
            axn[] axnArray = sFActiveSkill.ilz();
            if (axnArray != null) {
                for (axn axn2 : axnArray) {
                    if (!(axn2 instanceof aym)) continue;
                    list2.add((aym)axn2);
                }
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFComponentTooltipSkillCard", "collectStats() reagents failed for " + dhf2.ioq() + ": " + String.valueOf(throwable));
        }
        float f2 = sdt.aaa(sFActiveSkill, SFSkillConstants$SkillPartTypes.SKILLPART_BLOCKING_RESTART);
        if (f2 > 0.0f) {
            list.add(nfb.cxoa.aad(new nly(sdt.bhd(f2))).fjh());
        }
        if ((f = sdt.aaa(sFActiveSkill, SFSkillConstants$SkillPartTypes.SKILLPART_CHARGING)) > 0.0f) {
            list.add(nfb.cxob.aad(new nly(sdt.bhd(f))).fjh());
        }
    }

    public static Map afg(dhf dhf2) {
        LinkedHashMap<String, Float> linkedHashMap = new LinkedHashMap<String, Float>();
        if (!(dhf2 instanceof SFActiveSkill)) {
            return linkedHashMap;
        }
        try {
            axn[] axnArray = ((SFActiveSkill)dhf2).ilz();
            if (axnArray == null) {
                return linkedHashMap;
            }
            for (axn axn2 : axnArray) {
                float f;
                String string;
                if (!(axn2 instanceof axe) || (string = ((axe)axn2).cdu()) == null || !cuvi.contains(string)) continue;
                if (axn2 instanceof axf) {
                    axf axf2 = (axf)axn2;
                    f = axf2.cdz() ? dhk.aad(dhf2, axf2.cea()) : dhk.aac(dhf2, axf2.cea());
                } else {
                    if (!(axn2 instanceof axk)) continue;
                    f = ((axk)axn2).cei();
                }
                if (!(f > 0.0f)) continue;
                linkedHashMap.put(string, Float.valueOf(f));
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFComponentTooltipSkillCard", "computeResourceCosts() failed for " + dhf2.ioq() + ": " + String.valueOf(throwable));
        }
        return linkedHashMap;
    }

    private static float aaa(SFActiveSkill sFActiveSkill, SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        try {
            if (sFActiveSkill.aae(sFSkillConstants$SkillPartTypes) == null) {
                return 0.0f;
            }
            return sFActiveSkill.aac(sFSkillConstants$SkillPartTypes);
        }
        catch (Throwable throwable) {
            return 0.0f;
        }
    }

    private static String fpj(int n) {
        Object object;
        String string;
        qlo qlo2 = (qlo)qlo.vbh().get(n);
        if (qlo2 == null) {
            return "";
        }
        LinkedHashSet<Object> linkedHashSet = new LinkedHashSet<Object>();
        String string2 = sdt.aaa(qlo2.cfqp, cuvl);
        if (string2 != null) {
            linkedHashSet.add(string2);
        }
        if ((string = sdt.aaa(qlo2.cfqn, cuvk)) != null) {
            linkedHashSet.add(string);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        Object object2 = qlo2.cfqo.iterator();
        while (object2.hasNext()) {
            object = (String)object2.next();
            if (cuvi.contains(object)) continue;
            arrayList.add((String)object);
        }
        Collections.sort(arrayList);
        Object object3 = object2 = arrayList.isEmpty() ? sdt.aaa(qlo2.cfqp, cuvm) : (String)arrayList.get(0);
        if (object2 != null && linkedHashSet.size() < 3) {
            linkedHashSet.add(object2);
        }
        object = new ArrayList();
        for (String string3 : linkedHashSet) {
            object.add(string3.toUpperCase(Locale.ROOT));
        }
        return sdt.aaj((List)object, "  |  ");
    }

    private static String aaa(Set set2, List list) {
        if (set2 == null || set2.isEmpty()) {
            return null;
        }
        for (String string : list) {
            if (!set2.contains(string)) continue;
            return string;
        }
        if (list == cuvl || list == cuvm) {
            return null;
        }
        ArrayList arrayList = new ArrayList(set2);
        Collections.sort(arrayList);
        return (String)arrayList.get(0);
    }

    private static String aab(SFGuiDarkfall sFGuiDarkfall, String string) {
        String string2 = string;
        for (String string3 : cuvi) {
            string2 = string2.replaceAll("\\b" + string3 + "\\b(?! [A-Z])", Matcher.quoteReplacement(sdt.aaa(sFGuiDarkfall, string3, string3)));
        }
        return string2;
    }

    private static String aaa(SFGuiDarkfall sFGuiDarkfall, String string, String string2) {
        SFColorRGBA sFColorRGBA = "Health".equals(string) ? sFGuiDarkfall.annr.amyr : ("Stamina".equals(string) ? sFGuiDarkfall.annr.amyt : sFGuiDarkfall.annr.amyv);
        char c = '^';
        return c + "C" + sdt.adk(sFColorRGBA) + c + string2 + c + "N" + c;
    }

    private static String adk(SFColorRGBA sFColorRGBA) {
        return String.format("%02X%02X%02X%02X", Math.round(sFColorRGBA.r * 255.0f), Math.round(sFColorRGBA.g * 255.0f), Math.round(sFColorRGBA.b * 255.0f), 255);
    }

    private static int aaa(SFGuiDarkfall sFGuiDarkfall, kuh kuh2, int n, String string, kbp kbp2, SFColorRGBA sFColorRGBA) {
        hkc hkc2 = new hkc(sFGuiDarkfall.anur.anyk, "", kbp2, sFColorRGBA, false, 0L);
        hkc2.aah(string, 300, 150);
        int n2 = hkc2.lzt();
        icc icc2 = new icc(sFGuiDarkfall, null, new SFPoint(10, n), SFSize.btwg, hkc2, true);
        kuh2.aal(icc2);
        icc2.aaj(10, n, 300, n2);
        return n + n2;
    }

    private static void aaa(SFGuiDarkfall sFGuiDarkfall, kuh kuh2, int n, int n2, int n3, int n4, kbp kbp2, String string) {
        sdt.aaa(sFGuiDarkfall, kuh2, n, n2, n3, n4, cuvd);
        sdt.aaa(sFGuiDarkfall, kuh2, n, n2, n3, 1, cuvb);
        sdt.aaa(sFGuiDarkfall, kuh2, n, n2 + n4 - 1, n3, 1, cuvb);
        sdt.aaa(sFGuiDarkfall, kuh2, n, n2, 1, n4, cuvb);
        sdt.aaa(sFGuiDarkfall, kuh2, n + n3 - 1, n2, 1, n4, cuvb);
        kuh2.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, n4), new kxa(kbp2, cuvb, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), string));
    }

    private static void aaa(SFGuiDarkfall sFGuiDarkfall, kuh kuh2, int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, n4), sFGuiDarkfall.annr.awhl);
        kvo2.abw(sFColorRGBA);
        kuh2.aal(kvo2);
    }

    private static String bhd(float f) {
        if (Math.abs(f - (float)Math.round(f)) < 0.05f) {
            return String.valueOf(Math.round(f));
        }
        return String.format(Locale.ROOT, "%.1f", Float.valueOf(f));
    }

    private static String aaj(List list, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(string);
            }
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }
}

