// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class smo {
    private static final Pattern cxhl = Pattern.compile("(?:SFResourceName>\\s*<SFString Value|ResourceName)=\"([^\"]+)\"");
    private static final Pattern cxhm = Pattern.compile("<DescriptionFilename>\\s*<SFString Value=\"([^\"]+)\"");

    public static void main(String[] stringArray) {
        if (stringArray.length != 4) {
            System.out.println("Usage: SFBestiaryDraftGenerator <xml-files dir> <translations .properties> <output xml> <report txt>");
            System.exit(2);
        }
        File file = new File(stringArray[0]);
        Map map2 = smo.aal(new File(stringArray[1]));
        smq smq2 = smo.aam(new File(file, "gamelogicinfo/resourcetree.xml"));
        smq smq3 = smo.aaa(smq2, "r_Monsters");
        if (smq3 == null) {
            throw new IllegalStateException("r_Monsters not found in the resource tree");
        }
        Set set2 = smo.aan(file);
        ArrayList arrayList = new ArrayList();
        smo.aaa(smq3, arrayList);
        for (Object object : arrayList) {
            ((smp)object).DisplayName = smo.aaa(((smp)object).cxhn, map2);
            ((smp)object).cxho = smo.aaa(((smp)object).cxhn, file, set2);
        }
        smo.ajl(arrayList);
        smo.aaa(new File(stringArray[2]), arrayList);
        smo.aab(new File(stringArray[3]), arrayList);
        int n = 0;
        for (smp smp2 : arrayList) {
            if (smp2.cxho != null) continue;
            ++n;
        }
        System.out.println("Proposed " + n + " of " + arrayList.size() + " monster leaves. See " + stringArray[3]);
    }

    static Map aal(File file) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (String string : Files.readAllLines(file.toPath(), StandardCharsets.UTF_8)) {
            int n = string.indexOf(61);
            if (n <= 0 || string.startsWith("#")) continue;
            hashMap.put(string.substring(0, n).replace("\\ ", " ").trim().toLowerCase(Locale.ROOT), string.substring(n + 1).replace("\\ ", " ").trim());
        }
        return hashMap;
    }

    static smq aam(File file) {
        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file);
        smq smq2 = new smq("", null, null);
        smo.aaa(document.getDocumentElement(), smq2);
        return smq2;
    }

    private static void aaa(Element element, smq smq2) {
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || !"SFListItem".equals(node.getNodeName())) continue;
            Element element2 = (Element)node;
            smq smq3 = new smq(smo.aai(element2, "SFName"), smo.aai(element2, "SFDisplayName"), smq2);
            smq2.cxhs.add(smq3);
            smo.aaa(element2, smq3);
        }
    }

    private static String aai(Element element, String string) {
        for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (!(node instanceof Element) || !string.equals(node.getNodeName())) continue;
            for (Node node2 = node.getFirstChild(); node2 != null; node2 = node2.getNextSibling()) {
                if (!(node2 instanceof Element) || !"SFString".equals(node2.getNodeName())) continue;
                return ((Element)node2).getAttribute("Value");
            }
        }
        return null;
    }

    static smq aaa(smq smq2, String string) {
        if (string.equalsIgnoreCase(smq2.cxhp)) {
            return smq2;
        }
        for (smq smq3 : smq2.cxhs) {
            smq smq4 = smo.aaa(smq3, string);
            if (smq4 == null) continue;
            return smq4;
        }
        return null;
    }

    private static void aaa(smq smq2, List list) {
        if (smq2.cxhs.isEmpty()) {
            list.add(new smp(smq2));
            return;
        }
        for (smq smq3 : smq2.cxhs) {
            smo.aaa(smq3, list);
        }
    }

    /*
     * WARNING - void declaration
     */
    static Set aan(File file) {
        File[] fileArray;
        HashSet<String> hashSet = new HashSet<String>();
        for (String string : new String[]{"zones/dynamic_objects_spawnpoints.xml", "zones/filtered_dynamic_objects_spawnpoints.xml"}) {
            File file2 = new File(file, string);
            if (!file2.exists()) continue;
            Matcher matcher = cxhm.matcher(smo.aao(file2));
            while (matcher.find()) {
                hashSet.add(matcher.group(1).toLowerCase(Locale.ROOT));
            }
        }
        HashSet hashSet2 = new HashSet();
        File[] fileArray2 = new File(file, "object/spawnpoint").listFiles();
        if (fileArray2 != null) {
            for (File file3 : fileArray2) {
                String string = file3.getName().toLowerCase(Locale.ROOT);
                if (!string.endsWith(".xml") || string.startsWith("gamelogic_test") || !hashSet.contains(string)) continue;
                smo.aab(smo.aao(file3), hashSet2);
            }
        }
        if ((fileArray = new File(file, "object/spawntile").listFiles()) != null) {
            void var7_19;
            File[] fileArray3 = fileArray;
            int n = fileArray3.length;
            boolean bl = false;
            while (var7_19 < n) {
                File file4 = fileArray3[var7_19];
                if (file4.getName().toLowerCase(Locale.ROOT).endsWith(".xml")) {
                    smo.aab(smo.aao(file4), hashSet2);
                }
                ++var7_19;
            }
        }
        return hashSet2;
    }

    private static void aab(String string, Set set2) {
        Matcher matcher = cxhl.matcher(string);
        while (matcher.find()) {
            set2.add(matcher.group(1).toLowerCase(Locale.ROOT));
        }
    }

    private static String aao(File file) {
        return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
    }

    static String aaa(smq smq2, File file, Set set2) {
        if (smq2.crx("r_Pets") || smq2.crx("r_Pets Flying")) {
            return "pet";
        }
        if (smq2.crx("r_Delete when Possible")) {
            return "marked for deletion in the resource tree";
        }
        if (smq2.cxhp.equalsIgnoreCase("r_testmob")) {
            return "test monster";
        }
        File file2 = smo.aad(file, smq2.cxhp);
        if (file2 == null) {
            return "no server resource file";
        }
        if (smo.aao(file2).matches("(?s).*<Type>\\s*<SFString Value=\"CITIZEN\"/>.*")) {
            return "town NPC (Type CITIZEN)";
        }
        if (!set2.contains(smq2.cxhp.toLowerCase(Locale.ROOT))) {
            return "not spawned anywhere in the world";
        }
        return null;
    }

    static File aad(File file, String string) {
        File file2 = new File(file, "server/resource");
        File file3 = new File(file2, string.toLowerCase(Locale.ROOT) + ".xml");
        if (file3.exists()) {
            return file3;
        }
        File[] fileArray = file2.listFiles();
        if (fileArray != null) {
            for (File file4 : fileArray) {
                if (!file4.getName().equalsIgnoreCase(string + ".xml")) continue;
                return file4;
            }
        }
        return null;
    }

    static String aaa(smq smq2, Map map2) {
        Object object = smq2.cxhq != null ? smq2.cxhq : "display_name_" + smq2.cxhp;
        String string = (String)map2.get(((String)object).toLowerCase(Locale.ROOT));
        if (string == null || string.isEmpty()) {
            string = (String)map2.get(smq2.cxhp.toLowerCase(Locale.ROOT));
        }
        return string == null || string.isEmpty() ? smq2.cxhp : string;
    }

    public static void ajl(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object object : list) {
            if (((smp)object).cxho != null) continue;
            String string = ((smp)object).DisplayName.toLowerCase(Locale.ROOT);
            TreeMap treeMap = (TreeMap)linkedHashMap.get(string);
            if (treeMap == null) {
                treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                linkedHashMap.put(string, treeMap);
            }
            treeMap.put(((smp)object).cxhn.cxhp, object);
        }
        for (Object object : linkedHashMap.values()) {
            if (((TreeMap)object).size() < 2) continue;
            int n = 1;
            for (smp smp2 : ((TreeMap)object).values()) {
                smp2.cmmc = smo.fsg(n++);
            }
        }
    }

    public static String fsg(int n) {
        int[] nArray = new int[]{10, 9, 5, 4, 1};
        String[] stringArray = new String[]{"X", "IX", "V", "IV", "I"};
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nArray.length; ++i) {
            while (n >= nArray[i]) {
                stringBuilder.append(stringArray[i]);
                n -= nArray[i];
            }
        }
        return stringBuilder.toString();
    }

    private static void aaa(File file, List list) {
        try (PrintWriter printWriter = new PrintWriter(new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8));){
            printWriter.println("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
            printWriter.println("<!-- Bestiary configuration. SERVER ONLY: never ship this file to clients.");
            printWriter.println("     Drafted by spenefett.tools.bestiary.SFBestiaryDraftGenerator, then reviewed by hand.");
            printWriter.println("     A monster not listed under <Monsters> does not exist for the Bestiary. -->");
            printWriter.println("<BestiaryConfig>");
            printWriter.println("    <VersionInformation Incremental=\"0\" Major=\"0\" Minor=\"1\"/>");
            printWriter.println("    <!-- Kills needed for each knowledge stage, per tier: discovered, anatomy, drop rates. -->");
            printWriter.println("    <Thresholds Tier=\"LOW\" Kills=\"1,25,100\"/>");
            printWriter.println("    <Thresholds Tier=\"MID\" Kills=\"1,15,60\"/>");
            printWriter.println("    <Thresholds Tier=\"HIGH\" Kills=\"1,10,40\"/>");
            printWriter.println("    <Thresholds Tier=\"BOSS\" Kills=\"1,5,20\"/>");
            printWriter.println("    <!-- Hits with one damage type that reveal its rating, then its exact value, per tier. -->");
            printWriter.println("    <HitReveal Tier=\"LOW\" Rating=\"5\" Exact=\"15\"/>");
            printWriter.println("    <HitReveal Tier=\"MID\" Rating=\"10\" Exact=\"40\"/>");
            printWriter.println("    <HitReveal Tier=\"HIGH\" Rating=\"15\" Exact=\"60\"/>");
            printWriter.println("    <HitReveal Tier=\"BOSS\" Rating=\"20\" Exact=\"80\"/>");
            printWriter.println("    <!-- Loot is shown only when its real per-kill chance is at least MinChance. Its drop-rate");
            printWriter.println("         band: Often at or above Stage3, Sometimes at or above Stage4, Seldom below. -->");
            printWriter.println("    <LootReveal MinChance=\"0.05\" Stage3=\"0.5\" Stage4=\"0.2\"/>");
            printWriter.println("    <!-- Items that are never revealed, for one monster (Monster=\"r_X\") or all (Monster=\"*\"). -->");
            printWriter.println("    <SecretLoot>");
            printWriter.println("        <!-- <Secret Monster=\"*\" Item=\"r_example_item\"/> -->");
            printWriter.println("    </SecretLoot>");
            printWriter.println("    <Monsters>");
            for (smp smp2 : list) {
                if (smp2.cxho != null) continue;
                printWriter.print("        <Monster Resource=\"" + smo.crv(smp2.cxhn.cxhp) + "\"");
                if (!smp2.cmmc.isEmpty()) {
                    printWriter.print(" Variant=\"" + smp2.cmmc + "\"");
                }
                printWriter.println("/>  <!-- " + smo.crw(smp2.DisplayName) + " -->");
            }
            printWriter.println("    </Monsters>");
            printWriter.println("</BestiaryConfig>");
        }
    }

    private static void aab(File file, List list) {
        TreeMap<String, ArrayList<smp>> treeMap = new TreeMap<String, ArrayList<smp>>();
        int n = 0;
        for (Iterator iterator : list) {
            if (((smp)((Object)iterator)).cxho == null) {
                ++n;
                continue;
            }
            Map.Entry entry = (ArrayList<smp>)treeMap.get(((smp)((Object)iterator)).cxho);
            if (entry == null) {
                entry = new ArrayList<smp>();
                treeMap.put(((smp)((Object)iterator)).cxho, (ArrayList<smp>)((Object)entry));
            }
            entry.add(iterator);
        }
        try (PrintWriter printWriter = new PrintWriter(new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8));){
            printWriter.println("Bestiary draft: " + n + " proposed of " + list.size() + " monster leaves.");
            printWriter.println();
            printWriter.println("Variant tags:");
            for (Map.Entry entry : list) {
                if (((smp)((Object)entry)).cxho != null || ((smp)((Object)entry)).cmmc.isEmpty()) continue;
                printWriter.println("  " + ((smp)((Object)entry)).DisplayName + " " + ((smp)((Object)entry)).cmmc + "  (" + ((smp)((Object)entry)).cxhn.cxhp + ")");
            }
            for (Map.Entry entry : treeMap.entrySet()) {
                if (((String)entry.getKey()).equals("pet")) {
                    printWriter.println();
                    printWriter.println("Left out - pet: " + ((List)entry.getValue()).size() + " (not listed)");
                    continue;
                }
                printWriter.println();
                printWriter.println("Left out - " + (String)entry.getKey() + ": " + ((List)entry.getValue()).size());
                for (smp smp2 : (List)entry.getValue()) {
                    printWriter.println("  " + smp2.cxhn.cxhp + "  (" + smp2.DisplayName + ")");
                }
            }
        }
    }

    private static String crv(String string) {
        return string.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;");
    }

    private static String crw(String string) {
        return string.replace("--", "- -");
    }
}

