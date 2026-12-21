// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

final class hzu {
    private static final String bacx = "SFBestiaryMonsterData";
    private static final Pattern bady = Pattern.compile("<SFEffectName>\\s*<SFString Value=\"([^\"]+)\"");
    final float jhb;
    final Map badz;
    final List baea;
    final List baeb;
    final Map baec;
    final Set bafk;
    final Map bafl;
    final List bafm;
    private static final Map alkl = new HashMap();
    private static Map bapo = null;

    private hzu(float f, Map map2, List list, List list2, Map map3, Set set2, Map map4, List list3) {
        this.jhb = f;
        this.badz = map2;
        this.baea = list;
        this.baeb = list2;
        this.baec = map3;
        this.bafk = set2;
        this.bafl = map4;
        this.bafm = list3;
    }

    static synchronized hzu daw(int n) {
        Integer n2 = n;
        if (alkl.containsKey(n2)) {
            return (hzu)alkl.get(n2);
        }
        hzu hzu2 = hzu.dhs(n);
        alkl.put(n2, hzu2);
        return hzu2;
    }

    private static hzu dhs(int n) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        Document document;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        String string = sFListItemTree.dww(n);
        if (string == null) {
            return null;
        }
        String string2 = hzu.cgh(string);
        if (string2 == null) {
            nhv.aav(4, bacx, "load() No resource file for " + string);
            return null;
        }
        try {
            document = lrq.bfw("xml-files/server/resource/" + string2);
        }
        catch (acf acf2) {
            nhv.aav(4, bacx, "load() Could not read " + string2);
            return null;
        }
        float f = -1.0f;
        float f2 = 1.0f;
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        HashSet<String> hashSet = new HashSet<String>(Arrays.asList(rfk.cmli));
        NodeList nodeList = document.getElementsByTagName("SFFloatAttribute");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            object5 = (Element)nodeList.item(i);
            object4 = hzu.aac((Element)object5, "SFAttributeName");
            if (object4 == null) continue;
            if (((String)object4).equals("Health")) {
                object3 = hzu.aad((Element)object5, "SFMaxValue");
                f = object3 != null ? ((Float)object3).floatValue() : -1.0f;
                continue;
            }
            if (((String)object4).equals("Corpse Chance")) {
                object3 = hzu.aad((Element)object5, "SFValue");
                if (object3 == null) continue;
                f2 = ((Float)object3).floatValue();
                continue;
            }
            if (!hashSet.contains(object4) || (object3 = hzu.aad((Element)object5, "SFValue")) == null) continue;
            hashMap.put(object4, object3);
        }
        SFListItemTree sFListItemTree2 = SFGamelogicInfo.sbz();
        object5 = new LinkedHashSet();
        object4 = new ArrayList();
        object3 = document.getElementsByTagName("SFSkill");
        for (int i = 0; i < object3.getLength(); ++i) {
            int n2;
            object2 = hzu.aac((Element)object3.item(i), "SFSkillName");
            if (object2 == null || ((String)object2).toLowerCase(Locale.ROOT).contains("antitank") || (n2 = sFListItemTree2.arm((String)object2)) <= 0) continue;
            object = sFListItemTree2.dww(n2);
            boolean bl = hzu.aaa(sFListItemTree2, n2, "s_Weapon Skills");
            boolean bl2 = hzu.aaa(sFListItemTree2, n2, "s_Spells");
            if (!bl && !bl2) continue;
            Set set2 = hzu.ceh((String)object);
            object5.addAll(set2);
            if (!bl2 && !hzu.aaa(sFListItemTree2, n2, "s_Natural Special Attacks")) continue;
            object4.add(object);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string3 : rfk.aca(new HashMap()).keySet()) {
            if (!object5.contains(string3)) continue;
            arrayList.add(string3);
        }
        object2 = new HashSet();
        HashMap hashMap2 = new HashMap();
        object = new ArrayList();
        Map map2 = hzu.aaa(n, string, f2, object2, hashMap2, (List)object);
        return new hzu(f, hashMap, arrayList, (List)object4, map2, (Set)object2, hashMap2, (List)object);
    }

    private static Map aaa(int n, String string, float f, Set set2, Map map2, List list) {
        Object object2;
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        SFBestiaryConfig sFBestiaryConfig = SFGamelogicInfo.yrk();
        deb deb2 = (deb)SFGamelogicInfo.sdk().get(n);
        if (deb2 == null) {
            try {
                deb2 = new lxg().fsf(n);
            }
            catch (acf acf2) {
                nhv.aav(4, bacx, "lootRevealStages() No loot table for " + string);
                return hashMap;
            }
        }
        if (deb2 == null || sFBestiaryConfig == null) {
            return hashMap;
        }
        hzv hzv2 = new hzv();
        hzw hzw2 = new hzw();
        Map map3 = rfx.aaa(deb2.uat, f, dec.xfj(), hzv2);
        map3 = rfx.aaf(map3, rfx.aaa(deb2.uaw, 1.0f, 1.0f, hzw2));
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (Map.Entry object2 : map3.entrySet()) {
            int n2;
            boolean bl;
            object2 = sFListItemTree.dww((Integer)object2.getKey());
            boolean bl2 = bl = object2 == null || sFBestiaryConfig.afd(string, (String)object2);
            if (!bl && ((Float)object2.getValue()).floatValue() > 0.0f) {
                set2.add((Integer)object2.getKey());
            }
            if ((n2 = rfx.aaa(((Float)object2.getValue()).floatValue(), bl, sFBestiaryConfig.wpg(), sFBestiaryConfig.wph(), sFBestiaryConfig.wpi())) <= 0) continue;
            hashMap.put((Integer)object2.getKey(), n2);
        }
        for (Integer n3 : rfx.aak(deb2.uat, deb2.uaw)) {
            object2 = sFListItemTree.dww(n3);
            if (object2 == null || sFBestiaryConfig.afd(string, (String)object2)) continue;
            list.add(n3);
        }
        Map map4 = rfx.aaj(deb2.uat, deb2.uaw);
        for (Object object2 : set2) {
            String string2 = (String)map4.get(object2);
            if (string2 == null) continue;
            map2.put(object2, string2);
        }
        return hashMap;
    }

    private static boolean aaa(SFListItemTree sFListItemTree, int n, String string) {
        int n2 = sFListItemTree.arm(string);
        return n2 > 0 && sFListItemTree.adz(n, n2);
    }

    private static Set ceh(String string) {
        if (bapo == null) {
            bapo = hzu.gut();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String string2 = string.toLowerCase(Locale.ROOT);
        for (Map.Entry entry : bapo.entrySet()) {
            if (!((String)entry.getKey()).equals(string2) && !((String)entry.getKey()).startsWith(string2 + "_")) continue;
            linkedHashSet.addAll((Collection)entry.getValue());
        }
        return linkedHashSet;
    }

    private static Map gut() {
        HashMap hashMap = new HashMap();
        File file = new File(SFDarkfallConfig.bprh + SFDarkfallConfig.bpuv);
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            nhv.aav(4, bacx, "scanSkillFiles() Cannot list " + String.valueOf(file));
            return hashMap;
        }
        for (File file2 : fileArray) {
            String string = file2.getName().toLowerCase(Locale.ROOT);
            if (!string.endsWith(".xml")) continue;
            try {
                Matcher matcher = bady.matcher(new String(Files.readAllBytes(file2.toPath()), StandardCharsets.UTF_8));
                LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
                while (matcher.find()) {
                    String string2 = rfk.ciu(matcher.group(1));
                    if (string2 == null) continue;
                    linkedHashSet.add(string2);
                }
                if (linkedHashSet.isEmpty()) continue;
                hashMap.put(string.substring(0, string.length() - 4), linkedHashSet);
            }
            catch (IOException iOException) {
                // empty catch block
            }
        }
        return hashMap;
    }

    private static String cgh(String string) {
        String string2 = string.toLowerCase(Locale.ROOT) + ".xml";
        File file = new File(SFDarkfallConfig.bprh + "xml-files/server/resource/");
        if (new File(file, string2).exists()) {
            return string2;
        }
        File[] fileArray = file.listFiles();
        if (fileArray != null) {
            for (File file2 : fileArray) {
                if (!file2.getName().equalsIgnoreCase(string2)) continue;
                return file2.getName();
            }
        }
        return null;
    }

    private static String aac(Element element, String string) {
        Element element2 = hzu.aae(element, string);
        Element element3 = element2 == null ? null : hzu.aae(element2, "SFString");
        return element3 == null ? null : element3.getAttribute("Value");
    }

    private static Float aad(Element element, String string) {
        Element element2;
        Element element3 = hzu.aae(element, string);
        Element element4 = element2 = element3 == null ? null : hzu.aae(element3, "SFFloat");
        if (element2 == null) {
            return null;
        }
        try {
            return Float.valueOf(element2.getAttribute("Value"));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private static Element aae(Element element, String string) {
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || !string.equals(node.getNodeName())) continue;
            return (Element)node;
        }
        return null;
    }
}

