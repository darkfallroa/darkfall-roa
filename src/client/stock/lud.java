// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;
import spenefett.util.SFGamelogicInfo;

public class lud {
    private static final String bhzp = "Attack";
    private static final String bhzq = "EffectName";
    private static final String bhzr = "GlobalRateOfFire";
    private static final String bhzs = "Magnitude";
    private static final nmk bhzt = new nmk(0, 0, 1);
    private static final String bhzu = "Race";
    private static final String bhzv = "Radius";
    private static final String bhzw = "RateOfFire";
    private static final String bhzx = "ValidTargets";
    private static final String bhzy = "SFGuardTowerInfo";
    private static final String bhzz = "SFXName";
    private static final String biaa = "TowerType";
    private static final String biab = "WeaponsAndSpellsAttacks";

    public void bia(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bhzt);
        try {
            NodeList nodeList = document.getElementsByTagName(bhzy);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sdv();
            SFAIGuardTowerInfo sFAIGuardTowerInfo = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                sFAIGuardTowerInfo = null;
                try {
                    sFAIGuardTowerInfo = this.aek(nodeList.item(i));
                    string2 = sFAIGuardTowerInfo.dls();
                    if (map2.containsKey(new Integer(sFAIGuardTowerInfo.dlt()))) {
                        throw new acf("A GuardTower with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(sFAIGuardTowerInfo.dlt()), sFAIGuardTowerInfo);
                    continue;
                }
                catch (acf acf2) {
                    if (sFAIGuardTowerInfo != null && string2 != null) {
                        throw new acf("Parsing of GuardTower With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of GuardTower " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private float aaa(Node node, String string, boolean bl) {
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            if (bl) {
                throw new aci("Node '" + string + "' does not exist.");
            }
            return 0.0f;
        }
        float f = lrq.aba(node2);
        if (f <= 0.0f) {
            if (bl) {
                throw new aci("Invalid Node Value: " + f);
            }
            f = 0.0f;
        }
        return f;
    }

    private String aab(Node node, String string, boolean bl) {
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            if (bl) {
                throw new aci("Node '" + string + "' does not exist.");
            }
            return null;
        }
        String string2 = lrq.aay(node2);
        if ((string2 == null || string2.trim().equals("")) && bl) {
            throw new aci("Node '" + string + "' has invalid value.");
        }
        return string2;
    }

    private SFAIGuardTowerInfo aek(Node node) {
        String string = this.aab(node, "SFResourceName", true);
        int n = SFGamelogicInfo.sby().arm(string);
        SFAIGuardTowerInfo sFAIGuardTowerInfo = new SFAIGuardTowerInfo();
        sFAIGuardTowerInfo.asr(n);
        String string2 = this.aab(node, bhzu, true);
        int n2 = SFGamelogicInfo.sby().arm(string2);
        sFAIGuardTowerInfo.setRace(n2);
        string2 = this.aab(node, biaa, true);
        if (SFAIGuardTowerInfo$SFGuardTowerTypes.NPCCITY.name().equalsIgnoreCase(string2) || "City".equalsIgnoreCase(string2)) {
            sFAIGuardTowerInfo.aaa(SFAIGuardTowerInfo$SFGuardTowerTypes.NPCCITY);
        } else if (SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN.name().equalsIgnoreCase(string2)) {
            sFAIGuardTowerInfo.aaa(SFAIGuardTowerInfo$SFGuardTowerTypes.CLAN);
        } else if (SFAIGuardTowerInfo$SFGuardTowerTypes.FACTION.name().equalsIgnoreCase(string2)) {
            sFAIGuardTowerInfo.aaa(SFAIGuardTowerInfo$SFGuardTowerTypes.FACTION);
        } else if (SFAIGuardTowerInfo$SFGuardTowerTypes.TUTORIAL.name().equalsIgnoreCase(string2)) {
            sFAIGuardTowerInfo.aaa(SFAIGuardTowerInfo$SFGuardTowerTypes.TUTORIAL);
        } else {
            throw new aci("Invalid Node Value: " + string2);
        }
        sFAIGuardTowerInfo.setRadius(this.aaa(node, bhzv, true));
        float f = this.aaa(node, bhzr, true);
        sFAIGuardTowerInfo.aez(f);
        Node node2 = lrq.aaa(biab, node);
        List list = lrq.aac(bhzp, node2);
        for (Node node3 : list) {
            String string3 = this.aab(node3, bhzq, true);
            String string4 = this.aab(node3, bhzz, true);
            float f2 = this.aaa(node3, bhzs, true);
            float f3 = this.aaa(node3, bhzw, false);
            SFAIGuardTowerAttackInfo$ValidTargets sFAIGuardTowerAttackInfo$ValidTargets = this.ael(node3);
            f3 = f3 == 0.0f ? f : f3;
            SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo = new SFAIGuardTowerAttackInfo(string3, string4, f2, f3, sFAIGuardTowerAttackInfo$ValidTargets);
            sFAIGuardTowerInfo.aab(sFAIGuardTowerAttackInfo);
        }
        return sFAIGuardTowerInfo;
    }

    private SFAIGuardTowerAttackInfo$ValidTargets ael(Node node) {
        String string = this.aab(node, bhzx, false);
        if (string != null && !string.trim().isEmpty()) {
            if (string.equalsIgnoreCase(SFAIGuardTowerAttackInfo$ValidTargets.LAWFUL.name())) {
                return SFAIGuardTowerAttackInfo$ValidTargets.LAWFUL;
            }
            if (string.equalsIgnoreCase(SFAIGuardTowerAttackInfo$ValidTargets.LAWLESS.name())) {
                return SFAIGuardTowerAttackInfo$ValidTargets.LAWLESS;
            }
        }
        return SFAIGuardTowerAttackInfo$ValidTargets.ANY;
    }
}

