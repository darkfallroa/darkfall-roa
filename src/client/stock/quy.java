// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsTier;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFVector3;

public class quy {
    private static final nmk cjdi = new nmk(0, 1);

    public static qux vqd() {
        Document document;
        qux qux2 = new qux();
        String string = "xml-files/server/beneathroots/beneaththerrootsconfig.xml";
        try {
            document = lrq.bfw(string);
            lrq.aaa(document, cjdi);
        }
        catch (acf acf2) {
            return qux2;
        }
        quy.aaa(document, qux2);
        quy.aab(document, qux2);
        quy.aac(document, qux2);
        quy.aad(document, qux2);
        quy.aae(document, qux2);
        nhv.aav(0, "SFBeneathTheRootsConfigParser", "Config loaded: " + qux2.vpa().size() + " arena slots, " + qux2.vpb().size() + " tier configs");
        return qux2;
    }

    private static void aaa(Document document, qux qux2) {
        String string;
        int n;
        NodeList nodeList = document.getElementsByTagName("GlobalSettings");
        if (nodeList.getLength() == 0) {
            return;
        }
        NamedNodeMap namedNodeMap = nodeList.item(0).getAttributes();
        if (namedNodeMap == null) {
            return;
        }
        if (namedNodeMap.getNamedItem("TreeSpawnIntervalMinMinutes") != null) {
            qux2.bde(Float.parseFloat(namedNodeMap.getNamedItem("TreeSpawnIntervalMinMinutes").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("TreeSpawnIntervalMaxMinutes") != null) {
            qux2.bdf(Float.parseFloat(namedNodeMap.getNamedItem("TreeSpawnIntervalMaxMinutes").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("TreeTTLMinutes") != null) {
            qux2.bdg(Float.parseFloat(namedNodeMap.getNamedItem("TreeTTLMinutes").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("PvPCountdownMinutes") != null) {
            qux2.bdh(Float.parseFloat(namedNodeMap.getNamedItem("PvPCountdownMinutes").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("DamageZoneInitialDelayMinutes") != null) {
            qux2.bdi(Float.parseFloat(namedNodeMap.getNamedItem("DamageZoneInitialDelayMinutes").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("DamageZonePhaseIntervalMinutes") != null) {
            qux2.bdj(Float.parseFloat(namedNodeMap.getNamedItem("DamageZonePhaseIntervalMinutes").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("DamageZonePhasePercent") != null) {
            qux2.bdk(Float.parseFloat(namedNodeMap.getNamedItem("DamageZonePhasePercent").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("DamageZoneWarningDPS") != null) {
            qux2.bdl(Float.parseFloat(namedNodeMap.getNamedItem("DamageZoneWarningDPS").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("DamageZoneLethalDPS") != null) {
            qux2.bdm(Float.parseFloat(namedNodeMap.getNamedItem("DamageZoneLethalDPS").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("StormMarkerCount") != null) {
            qux2.enz(Integer.parseInt(namedNodeMap.getNamedItem("StormMarkerCount").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("StormMarkerResourceName") != null) {
            qux2.cfa(namedNodeMap.getNamedItem("StormMarkerResourceName").getNodeValue());
        }
        if (namedNodeMap.getNamedItem("DamageZoneShrinkDurationMinutes") != null) {
            qux2.bdn(Float.parseFloat(namedNodeMap.getNamedItem("DamageZoneShrinkDurationMinutes").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("DamageZoneMinRadiusPercent") != null) {
            qux2.bdo(Float.parseFloat(namedNodeMap.getNamedItem("DamageZoneMinRadiusPercent").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("DamageZoneMoveCadenceSeconds") != null) {
            qux2.bdp(Float.parseFloat(namedNodeMap.getNamedItem("DamageZoneMoveCadenceSeconds").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("ChannelDuration") != null) {
            qux2.ald(Double.parseDouble(namedNodeMap.getNamedItem("ChannelDuration").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("MaxConcurrentTrees") != null) {
            qux2.eoa(Integer.parseInt(namedNodeMap.getNamedItem("MaxConcurrentTrees").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("StartingInfamy") != null) {
            qux2.eoc(Integer.parseInt(namedNodeMap.getNamedItem("StartingInfamy").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("InfamyKFactor") != null) {
            qux2.eod(Integer.parseInt(namedNodeMap.getNamedItem("InfamyKFactor").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("InfamyPvEOnlyGain") != null) {
            qux2.eoe(Integer.parseInt(namedNodeMap.getNamedItem("InfamyPvEOnlyGain").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("MatchmakerInitialWindow") != null) {
            qux2.ale(Double.parseDouble(namedNodeMap.getNamedItem("MatchmakerInitialWindow").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("MatchmakerWindowExpansion") != null) {
            qux2.alf(Double.parseDouble(namedNodeMap.getNamedItem("MatchmakerWindowExpansion").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("MatchmakerExpansionInterval") != null) {
            qux2.alg(Double.parseDouble(namedNodeMap.getNamedItem("MatchmakerExpansionInterval").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("TreeSpawnYOffset") != null) {
            qux2.bdq(Float.parseFloat(namedNodeMap.getNamedItem("TreeSpawnYOffset").getNodeValue()));
        }
        if (namedNodeMap.getNamedItem("TreePortalResourceName") != null && (n = SFResourceConstants.apv(string = namedNodeMap.getNamedItem("TreePortalResourceName").getNodeValue())) > 0) {
            qux2.eob(n);
        }
    }

    private static void aab(Document document, qux qux2) {
        NodeList nodeList = document.getElementsByTagName("InfamyBracket");
        if (nodeList.getLength() == 0) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            if (namedNodeMap == null) continue;
            String string = namedNodeMap.getNamedItem("Name").getNodeValue();
            int n = Integer.parseInt(namedNodeMap.getNamedItem("MinInfamy").getNodeValue());
            int n2 = Integer.parseInt(namedNodeMap.getNamedItem("MaxInfamy").getNodeValue());
            float f = Float.parseFloat(namedNodeMap.getNamedItem("RewardMultiplier").getNodeValue());
            arrayList.add(new qva(string, n, n2, f));
        }
        if (!arrayList.isEmpty()) {
            qux2.ahh(arrayList);
        }
    }

    private static void aac(Document document, qux qux2) {
        NodeList nodeList = document.getElementsByTagName("TreeSpawnArea");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            if (namedNodeMap == null) continue;
            qvd qvd2 = new qvd();
            String string = "DEFAULT";
            if (namedNodeMap.getNamedItem("AreaName") != null) {
                string = namedNodeMap.getNamedItem("AreaName").getNodeValue().trim();
            }
            qvd2.akb(string);
            if (namedNodeMap.getNamedItem("X1") != null) {
                qvd2.bdr(Float.parseFloat(namedNodeMap.getNamedItem("X1").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("X2") != null) {
                qvd2.bds(Float.parseFloat(namedNodeMap.getNamedItem("X2").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("Z1") != null) {
                qvd2.bdt(Float.parseFloat(namedNodeMap.getNamedItem("Z1").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("Z2") != null) {
                qvd2.bdu(Float.parseFloat(namedNodeMap.getNamedItem("Z2").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("MaxAngle") != null) {
                qvd2.eoj(Integer.parseInt(namedNodeMap.getNamedItem("MaxAngle").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("MinElevation") != null) {
                qvd2.bdv(Float.parseFloat(namedNodeMap.getNamedItem("MinElevation").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("MaxElevation") != null) {
                qvd2.bdw(Float.parseFloat(namedNodeMap.getNamedItem("MaxElevation").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("SpawnYOffset") != null) {
                qvd2.ape(Float.parseFloat(namedNodeMap.getNamedItem("SpawnYOffset").getNodeValue()));
            }
            qux2.aaa(string, qvd2);
        }
    }

    private static void aad(Document document, qux qux2) {
        NodeList nodeList = document.getElementsByTagName("TierConfig");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            String string;
            int n;
            int n2;
            int n3;
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            if (namedNodeMap == null) continue;
            qvf qvf2 = new qvf();
            String string2 = namedNodeMap.getNamedItem("Tier").getNodeValue();
            SFBeneathTheRootsTier sFBeneathTheRootsTier = SFBeneathTheRootsTier.fromString(string2);
            if (sFBeneathTheRootsTier == null) continue;
            qvf2.aab(sFBeneathTheRootsTier);
            String string3 = namedNodeMap.getNamedItem("ArenaSize").getNodeValue();
            SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize = SFBeneathTheRootsArenaSize.fromString(string3);
            if (sFBeneathTheRootsArenaSize == null) continue;
            qvf2.aaa(sFBeneathTheRootsArenaSize);
            if (namedNodeMap.getNamedItem("MinGearScore") != null) {
                qvf2.eom(Integer.parseInt(namedNodeMap.getNamedItem("MinGearScore").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("GearScoreSoftCap") != null) {
                qvf2.eon(Integer.parseInt(namedNodeMap.getNamedItem("GearScoreSoftCap").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("GearScoreSoftCapRatio") != null) {
                qvf2.bdx(Float.parseFloat(namedNodeMap.getNamedItem("GearScoreSoftCapRatio").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("MinLoot") != null) {
                qvf2.cej(Integer.parseInt(namedNodeMap.getNamedItem("MinLoot").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("MaxLoot") != null) {
                qvf2.cek(Integer.parseInt(namedNodeMap.getNamedItem("MaxLoot").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("PvEKillThreshold") != null) {
                qvf2.eoo(Integer.parseInt(namedNodeMap.getNamedItem("PvEKillThreshold").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("MobCount") != null) {
                qvf2.eoq(Integer.parseInt(namedNodeMap.getNamedItem("MobCount").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("SpawnResourceType") != null) {
                qvf2.ceq(Integer.parseInt(namedNodeMap.getNamedItem("SpawnResourceType").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("BossResourceType") != null) {
                qvf2.eop(Integer.parseInt(namedNodeMap.getNamedItem("BossResourceType").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("LootResourceType") != null) {
                qvf2.cer(Integer.parseInt(namedNodeMap.getNamedItem("LootResourceType").getNodeValue()));
            }
            if ((n3 = quy.aaa(namedNodeMap, "SpawnResourceName", sFBeneathTheRootsTier, sFBeneathTheRootsArenaSize)) > 0) {
                qvf2.ceq(n3);
            }
            if ((n2 = quy.aaa(namedNodeMap, "BossResourceName", sFBeneathTheRootsTier, sFBeneathTheRootsArenaSize)) > 0) {
                qvf2.eop(n2);
            }
            if ((n = quy.aaa(namedNodeMap, "LootResourceName", sFBeneathTheRootsTier, sFBeneathTheRootsArenaSize)) > 0) {
                qvf2.cer(n);
            }
            if (namedNodeMap.getNamedItem("GoldMin") != null) {
                qvf2.eor(Integer.parseInt(namedNodeMap.getNamedItem("GoldMin").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("GoldMax") != null) {
                qvf2.eos(Integer.parseInt(namedNodeMap.getNamedItem("GoldMax").getNodeValue()));
            }
            if (namedNodeMap.getNamedItem("LootResourceNames") != null && (string = namedNodeMap.getNamedItem("LootResourceNames").getNodeValue()) != null) {
                String[] stringArray = string.split(",");
                for (int j = 0; j < stringArray.length; ++j) {
                    int n4;
                    String string4 = stringArray[j].trim();
                    if (string4.length() == 0 || (n4 = SFResourceConstants.apv(string4)) <= 0) continue;
                    qvf2.eot(n4);
                }
            }
            qux2.aab(qvf2);
        }
    }

    private static void aae(Document document, qux qux2) {
        NodeList nodeList = document.getElementsByTagName("ArenaSlot");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            NamedNodeMap namedNodeMap = nodeList.item(i).getAttributes();
            if (namedNodeMap == null) continue;
            quw quw2 = new quw();
            quw2.enx(i);
            String string = namedNodeMap.getNamedItem("ArenaSize").getNodeValue();
            SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize = SFBeneathTheRootsArenaSize.fromString(string);
            if (sFBeneathTheRootsArenaSize == null) continue;
            quw2.aaa(sFBeneathTheRootsArenaSize);
            if (namedNodeMap.getNamedItem("ArenaRadius") != null) {
                quw2.bdd(Float.parseFloat(namedNodeMap.getNamedItem("ArenaRadius").getNodeValue()));
            }
            quw2.alu(quy.aaa(namedNodeMap, "CenterX", "CenterY", "CenterZ"));
            quw2.alv(quy.aaa(namedNodeMap, "Team1X", "Team1Y", "Team1Z"));
            quw2.alw(quy.aaa(namedNodeMap, "Team2X", "Team2Y", "Team2Z"));
            quw2.alx(quy.aaa(namedNodeMap, "ChestX", "ChestY", "ChestZ"));
            quw2.aly(quy.aaa(namedNodeMap, "ExitX", "ExitY", "ExitZ"));
            quw2.alz(quy.aaa(namedNodeMap, "ChainX", "ChainY", "ChainZ"));
            qux2.aaa(quw2);
        }
    }

    private static int aaa(NamedNodeMap namedNodeMap, String string, SFBeneathTheRootsTier sFBeneathTheRootsTier, SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        if (namedNodeMap.getNamedItem(string) == null) {
            return -1;
        }
        String string2 = namedNodeMap.getNamedItem(string).getNodeValue();
        if (string2 == null || string2.length() == 0) {
            return -1;
        }
        int n = SFResourceConstants.apv(string2);
        if (n <= 0) {
            // empty if block
        }
        return n;
    }

    private static SFVector3 aaa(NamedNodeMap namedNodeMap, String string, String string2, String string3) {
        if (namedNodeMap.getNamedItem(string) == null || namedNodeMap.getNamedItem(string2) == null || namedNodeMap.getNamedItem(string3) == null) {
            return null;
        }
        float f = Float.parseFloat(namedNodeMap.getNamedItem(string).getNodeValue());
        float f2 = Float.parseFloat(namedNodeMap.getNamedItem(string2).getNodeValue());
        float f3 = Float.parseFloat(namedNodeMap.getNamedItem(string3).getNodeValue());
        return new SFVector3(f, f2, f3);
    }
}

