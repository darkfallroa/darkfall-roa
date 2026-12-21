// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.worldevent.SFWorldEventTier;
import spenefett.util.SFGamelogicInfo;

public class duq {
    private static final nmk zke = new nmk(0, 1);
    private static final String zkf = "NONE";

    public static List jqn() {
        Object object;
        Object object2;
        Object object3;
        Document document;
        ArrayList arrayList = ner.rzj();
        String string = "xml-files/server/worldevent/worldeventconfig.xml";
        try {
            document = lrq.bfw(string);
            lrq.aaa(document, zke);
        }
        catch (acf acf2) {
            return arrayList;
        }
        Map map2 = ner.rzk();
        Object object4 = new dur();
        NodeList nodeList = document.getElementsByTagName("SpawnArea");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            if (namedNodeMap == null) continue;
            object3 = new dur();
            if (namedNodeMap.getNamedItem("X1") != null) {
                ((dur)object3).zkg = Float.parseFloat(namedNodeMap.getNamedItem("X1").getNodeValue());
            }
            if (namedNodeMap.getNamedItem("X2") != null) {
                ((dur)object3).zkh = Float.parseFloat(namedNodeMap.getNamedItem("X2").getNodeValue());
            }
            if (namedNodeMap.getNamedItem("Z1") != null) {
                ((dur)object3).zki = Float.parseFloat(namedNodeMap.getNamedItem("Z1").getNodeValue());
            }
            if (namedNodeMap.getNamedItem("Z2") != null) {
                ((dur)object3).zkj = Float.parseFloat(namedNodeMap.getNamedItem("Z2").getNodeValue());
            }
            if (namedNodeMap.getNamedItem("MaxAngle") != null) {
                ((dur)object3).qan = Integer.parseInt(namedNodeMap.getNamedItem("MaxAngle").getNodeValue());
            }
            if (namedNodeMap.getNamedItem("MinElevation") != null) {
                ((dur)object3).qao = Float.parseFloat(namedNodeMap.getNamedItem("MinElevation").getNodeValue());
            }
            if (namedNodeMap.getNamedItem("MaxElevation") != null) {
                ((dur)object3).qap = Float.parseFloat(namedNodeMap.getNamedItem("MaxElevation").getNodeValue());
            }
            if (namedNodeMap.getNamedItem("SpawnYOffset") != null) {
                ((dur)object3).zkk = Float.parseFloat(namedNodeMap.getNamedItem("SpawnYOffset").getNodeValue());
            }
            object2 = zkf;
            if (namedNodeMap.getNamedItem("AreaName") != null && (object = namedNodeMap.getNamedItem("AreaName").getNodeValue()) != null && !((String)object).trim().isEmpty()) {
                object2 = ((String)object).trim();
            }
            object = ((String)object2).toUpperCase();
            map2.put(object, object3);
            if (zkf.equals(object)) {
                object4 = object3;
                continue;
            }
            if (i != 0 || map2.containsKey(zkf)) continue;
            object4 = object3;
        }
        NodeList nodeList2 = document.getElementsByTagName("EventTier");
        for (int i = 0; i < nodeList2.getLength(); ++i) {
            object3 = nodeList2.item(i);
            object2 = object3.getAttributes();
            object = new dup();
            String string2 = object2.getNamedItem("Name").getNodeValue();
            SFWorldEventTier sFWorldEventTier = SFWorldEventTier.fromString(string2);
            if (sFWorldEventTier == null) continue;
            ((dup)object).aaa(sFWorldEventTier);
            if (object2.getNamedItem("Enabled") != null) {
                ((dup)object).setEnabled(Boolean.parseBoolean(object2.getNamedItem("Enabled").getNodeValue()));
            }
            ((dup)object).setDisplayName(object2.getNamedItem("DisplayName").getNodeValue());
            ((dup)object).cej(Integer.parseInt(object2.getNamedItem("MinLoot").getNodeValue()));
            ((dup)object).cek(Integer.parseInt(object2.getNamedItem("MaxLoot").getNodeValue()));
            ((dup)object).aot(Float.parseFloat(object2.getNamedItem("MinRespawnMinutes").getNodeValue()));
            ((dup)object).aou(Float.parseFloat(object2.getNamedItem("MaxRespawnMinutes").getNodeValue()));
            ((dup)object).aov(Float.parseFloat(object2.getNamedItem("MinAnnouncementMinutes").getNodeValue()));
            ((dup)object).aow(Float.parseFloat(object2.getNamedItem("MaxAnnouncementMinutes").getNodeValue()));
            ((dup)object).aox(Float.parseFloat(object2.getNamedItem("LiveDurationMinutes").getNodeValue()));
            if (object2.getNamedItem("PrimetimeStartHourUTC") != null) {
                ((dup)object).cem(Integer.parseInt(object2.getNamedItem("PrimetimeStartHourUTC").getNodeValue()));
            }
            if (object2.getNamedItem("PrimetimeEndHourUTC") != null) {
                ((dup)object).cen(Integer.parseInt(object2.getNamedItem("PrimetimeEndHourUTC").getNodeValue()));
            }
            ((dup)object).aoy(((dur)object4).zkg);
            ((dup)object).aoz(((dur)object4).zkh);
            ((dup)object).apa(((dur)object4).zki);
            ((dup)object).apb(((dur)object4).zkj);
            ((dup)object).cel(((dur)object4).qan);
            ((dup)object).apc(((dur)object4).qao);
            ((dup)object).apd(((dur)object4).qap);
            NodeList nodeList3 = ((Element)object3).getElementsByTagName("Resource");
            for (int j = 0; j < nodeList3.getLength(); ++j) {
                dur dur2;
                dur dur3;
                int n;
                String string3;
                Node node = nodeList3.item(j);
                NamedNodeMap namedNodeMap = node.getAttributes();
                duu duu2 = new duu();
                String string4 = namedNodeMap.getNamedItem("SpawnType").getNodeValue();
                String string5 = namedNodeMap.getNamedItem("LootType").getNodeValue();
                String string6 = namedNodeMap.getNamedItem("DisplayName").getNodeValue();
                String string7 = zkf;
                int n2 = 1;
                if (namedNodeMap.getNamedItem("Weight") != null) {
                    n2 = Integer.parseInt(namedNodeMap.getNamedItem("Weight").getNodeValue());
                }
                if (namedNodeMap.getNamedItem("AreaName") != null && (string3 = namedNodeMap.getNamedItem("AreaName").getNodeValue()) != null && !string3.trim().isEmpty()) {
                    string7 = string3.trim();
                }
                int n3 = SFGamelogicInfo.sby().arm(string4);
                int n4 = SFGamelogicInfo.sby().arm(string5);
                if (n3 <= 0 || n4 <= 0) continue;
                duu2.ceq(n3);
                duu2.cer(n4);
                duu2.setDisplayName(string6);
                duu2.ces(n2);
                duu2.akb(string7);
                if (namedNodeMap.getNamedItem("FillerType") != null && (n = SFGamelogicInfo.sby().arm(namedNodeMap.getNamedItem("FillerType").getNodeValue())) > 0) {
                    duu2.cet(n);
                }
                if (namedNodeMap.getNamedItem("FillerMinLoot") != null) {
                    duu2.ceu(Integer.parseInt(namedNodeMap.getNamedItem("FillerMinLoot").getNodeValue()));
                }
                if (namedNodeMap.getNamedItem("FillerMaxLoot") != null) {
                    duu2.cev(Integer.parseInt(namedNodeMap.getNamedItem("FillerMaxLoot").getNodeValue()));
                }
                if (!zkf.equalsIgnoreCase(string7) && (dur3 = (dur)map2.get(string7.toUpperCase())) != null) {
                    duu2.aaa(dur3.zkg, dur3.zkh, dur3.zki, dur3.zkj, dur3.qan, dur3.qao, dur3.qap, dur3.zkk);
                }
                if (zkf.equalsIgnoreCase(string7) && (dur2 = (dur)map2.get(zkf)) != null) {
                    duu2.ape(dur2.zkk);
                }
                ((dup)object).aab(duu2);
            }
            arrayList.add(object);
        }
        if (!arrayList.isEmpty()) {
            nhv.aav(0, "SFWorldEventConfigParser", "World event config loaded: " + arrayList.size() + " tier(s)");
        }
        return arrayList;
    }
}

