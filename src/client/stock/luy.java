// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.ai.spawnpoint.ChampionSpawn;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class luy {
    private final String bidp = "xml-files/object/spawnpoint/";
    private final String bidq = "xml-files/object/spawntile/";

    public SFGUID biq(String string) {
        Node node = this.bit(string);
        if (node == null) {
            return null;
        }
        Node node2 = lrq.aaa("Guid", node);
        if (node2 == null) {
            assert (false);
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() GUID Missing.Corrupted " + string);
            return null;
        }
        return lrq.abo(node2);
    }

    public String bir(String string) {
        Node node = this.bit(string);
        if (node == null) {
            return null;
        }
        Node node2 = lrq.aaa("SpawnPointName", node);
        if (node2 == null) {
            assert (false);
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Name Missing.Corrupted " + string);
            return null;
        }
        return lrq.aay(node2);
    }

    public SFAISpawnpoint bis(String string) {
        Node node = this.bit(string);
        SFAISpawnpoint sFAISpawnpoint = new SFAISpawnpoint();
        this.aaa(sFAISpawnpoint, node);
        this.aab(sFAISpawnpoint, node);
        return sFAISpawnpoint;
    }

    private SFAISpawnpoint aaa(SFAISpawnpoint sFAISpawnpoint, Node node) {
        Node node2;
        Node node3;
        Node node4;
        int n;
        Object object;
        Node node5;
        Object object2;
        Node node6;
        int n2;
        Object object3;
        Node node7;
        Object object4;
        Object object5;
        Object object6;
        Node node8 = lrq.aaa("SpawnPointName", node);
        if (node8 == null) {
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Name Missing.Corrupted " + sFAISpawnpoint.toString());
            assert (false);
            return null;
        }
        sFAISpawnpoint.ahi(lrq.aay(node8));
        Node node9 = lrq.aaa("Radius", node);
        if (node9 == null) {
            assert (false);
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Radius Missing.Corrupted " + String.valueOf(sFAISpawnpoint));
            return null;
        }
        sFAISpawnpoint.aev(lrq.aba(node9));
        Node node10 = lrq.aaa("SpawnPointAlignment", node);
        if (node10 == null) {
            sFAISpawnpoint.aew(0.0f);
        } else {
            sFAISpawnpoint.aew(lrq.aba(node10));
        }
        Node node11 = lrq.aaa("SpawnPointAlignmentGroup", node);
        if (node11 == null) {
            sFAISpawnpoint.agx(false);
        } else {
            sFAISpawnpoint.agx(lrq.abf(node11));
        }
        Node node12 = lrq.aaa("SpawnPointAlignmentRange", node);
        if (node12 != null) {
            sFAISpawnpoint.aex(lrq.aba(node12));
        }
        Node node13 = lrq.aaa("LoiterPoints", node);
        if (node13 != null) {
            object6 = lrq.aac("LoiterPoint", node13);
            object5 = new ArrayList();
            for (int i = 0; i < object6.size(); ++i) {
                object4 = lrq.abh((Node)object6.get(i));
                if (object4 == null) continue;
                object5.add(object4);
            }
            if (!object5.isEmpty()) {
                sFAISpawnpoint.aan(object5.toArray(new SFVector3[object5.size()]));
            }
        }
        object6 = new ChampionSpawn(sFAISpawnpoint);
        object5 = lrq.aaa("Champion", node);
        if (object5 != null) {
            ((ChampionSpawn)object6).setActive(true);
            Node node14 = lrq.aaa("SpawnStages", (Node)object5);
            object4 = lrq.aac("Stage", node14);
            if (object4.size() == 0) {
                ((ChampionSpawn)object6).setActive(false);
            } else {
                node7 = lrq.aaa("Cooldown", (Node)object5);
                ((ChampionSpawn)object6).aas(lrq.abe(node7));
                object3 = lrq.aaa("Intermission", (Node)object5);
                ((ChampionSpawn)object6).abu(lrq.abc((Node)object3));
                for (n2 = 0; n2 < object4.size(); ++n2) {
                    Object object7;
                    Object object8;
                    Node node15 = (Node)object4.get(n2);
                    node6 = lrq.aaa("StageNumber", node15);
                    int n3 = lrq.abd(node6);
                    object2 = lrq.aaa("PointsToAdvance", node15);
                    int n4 = lrq.abd((Node)object2);
                    Node node16 = lrq.aaa("CompletionTime", node15);
                    double d = lrq.abc(node16);
                    node5 = lrq.aaa("ResourceSpawnList", node15);
                    object = lrq.aaa("ChampionResource", node5);
                    String string = null;
                    n = -1;
                    int n5 = 0;
                    if (object != null) {
                        object8 = lrq.aaa("SFResourceName", (Node)object);
                        string = lrq.aay((Node)object8);
                        n = SFGamelogicInfo.sby().arm(string);
                        if (SFDarkfallConfig.saf() && !SFGamelogicInfo.sdk().containsKey(n)) {
                            object7 = new lxg();
                            try {
                                ((lxg)object7).dlz(n);
                            }
                            catch (acf acf2) {
                                nhv.aad("Exception parsing monster loot", acf2);
                            }
                        }
                        if (!SFGamelogicInfo.scz().containsKey(n)) {
                            try {
                                lxn.bjw(string);
                            }
                            catch (acf acf3) {
                                nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() MonsterInfo of resource '" + string + "' could not be loaded.");
                                nhv.aad("SFSpawnPointTemplateParser", acf3);
                            }
                        }
                        object7 = lrq.aaa("PointValue", (Node)object);
                        n5 = lrq.abd((Node)object7);
                    }
                    object8 = lrq.aac("ResourceSpawn", node5);
                    object7 = new HashMap();
                    for (int i = 0; i < object8.size(); ++i) {
                        Node node17 = (Node)object8.get(i);
                        Node node18 = lrq.aaa("SFResourceName", node17);
                        Node node19 = lrq.aaa("PointValue", node17);
                        String string2 = lrq.aay(node18);
                        int n6 = lrq.abd(node19);
                        int n7 = SFGamelogicInfo.sby().arm(string2);
                        if (!SFGamelogicInfo.scz().containsKey(n7)) {
                            try {
                                lxn.bjw(string2);
                            }
                            catch (acf acf4) {
                                nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() MonsterInfo of resource '" + string2 + "' could not be loaded.");
                                nhv.aad("SFSpawnPointTemplateParser", acf4);
                            }
                        }
                        object7.put(string2, n6);
                    }
                    ((ChampionSpawn)object6).aaa(n3, n4, d, (Map)object7, string, n, n5);
                }
            }
        }
        sFAISpawnpoint.aaa((ChampionSpawn)object6);
        Node node20 = lrq.aaa("NamedSpawn", node);
        if (node20 != null) {
            Node node21;
            object4 = lrq.aaa("NamedSpawnActive", node20);
            if (object4 == null) {
                sFAISpawnpoint.agy(false);
            } else {
                sFAISpawnpoint.agy(lrq.abf((Node)object4));
            }
            node7 = lrq.aaa("SFResourceName", node20);
            if (node7 != null) {
                object3 = lrq.aay(node7);
                sFAISpawnpoint.ahk((String)object3);
                n2 = SFGamelogicInfo.sby().arm((String)object3);
                if (!SFGamelogicInfo.scz().containsKey(n2)) {
                    try {
                        lxn.bjw((String)object3);
                    }
                    catch (acf acf5) {
                        nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() MonsterInfo of resource '" + (String)object3 + "' could not be loaded.");
                        nhv.aad("SFSpawnPointTemplateParser", acf5);
                    }
                }
            }
            if ((object3 = lrq.aaa("NamedSpawnMinKills", node20)) != null) {
                sFAISpawnpoint.asc(lrq.abd((Node)object3));
            }
            if ((node21 = lrq.aaa("NamedSpawnProbability", node20)) != null) {
                sFAISpawnpoint.aey(lrq.aba(node21) * 100.0f);
            }
        }
        if ((object4 = lrq.aaa("RespawnIndividualDelay", node)) == null) {
            assert (false);
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() RESPAWN_INDIVIDUAL_DELAY Missing.Corrupted " + String.valueOf(sFAISpawnpoint));
            return null;
        }
        node7 = lrq.aaa("SpawnPointRespawnIndividualDelayMin", (Node)object4);
        if (node7 == null) {
            assert (false);
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() RESPAWN_INDIVIDUAL_DELAY_MIN Missing.Corrupted " + String.valueOf(sFAISpawnpoint));
            return null;
        }
        object3 = lrq.aaa("SpawnPointRespawnIndividualDelayMax", (Node)object4);
        if (object3 == null) {
            assert (false);
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() RESPAWN_INDIVIDUAL_DELAY_MAX Missing.Corrupted " + String.valueOf(sFAISpawnpoint));
            return null;
        }
        float f = lrq.aba(node7);
        float f2 = lrq.aba((Node)object3);
        sFAISpawnpoint.aet(f);
        sFAISpawnpoint.aes(f2);
        sFAISpawnpoint.aeu((f + f2) / 2.0f);
        node6 = lrq.aaa("SpawnPointRevengeMemory", node);
        if (node6 != null) {
            sFAISpawnpoint.acb(lrq.abc(node6));
        }
        if ((object2 = lrq.aac("ResourceSpawn", node4 = lrq.aaa("ResourceSpawnList", node))).size() == 0) {
            assert (false);
            nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Spawn List Corrupted.");
            return null;
        }
        HashMap<Object, Integer> hashMap = new HashMap<Object, Integer>();
        for (int i = 0; i < object2.size(); ++i) {
            Node node22 = (Node)object2.get(i);
            node3 = lrq.aaa("SFResourceName", node22);
            node5 = lrq.aaa("SpawnPointResourceSpawnProbability", node22);
            if (node4 == null || node22 == null || node3 == null || node5 == null) {
                assert (false);
                nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Spawn List Corrupted.");
                return null;
            }
            object = lrq.aay(node3);
            int n8 = lrq.abd(node5);
            n = SFGamelogicInfo.sby().arm((String)object);
            if (!SFGamelogicInfo.scz().containsKey(n)) {
                try {
                    lxn.bjw((String)object);
                }
                catch (acf acf6) {
                    nhv.aav(5, "SFSpawnPointTemplateParser", "getCommonAttributes() MonsterInfo of resource '" + (String)object + "' could not be loaded.");
                    nhv.aad("SFSpawnPointTemplateParser", acf6);
                }
            }
            if (SFDarkfallConfig.saf() && !SFGamelogicInfo.sdk().containsKey(n)) {
                lxg lxg2 = new lxg();
                try {
                    lxg2.dlz(n);
                }
                catch (acf acf7) {
                    nhv.aad("Exception parsing monster loot", acf7);
                }
            }
            hashMap.put(object, new Integer(n8));
        }
        sFAISpawnpoint.aaj(hashMap);
        Node node23 = lrq.aaa("SpawnScaling", node);
        if (node23 != null && (node2 = lrq.aaa("Active", node23)) != null && !lrq.abf(node2)) {
            sFAISpawnpoint.bwa(true);
        }
        Node node24 = lrq.aaa("SFNavMesh", node);
        node3 = lrq.aaa("SpawnPointNavMeshName", node24);
        node5 = lrq.aaa("SpawnPointNavMeshType", node24);
        sFAISpawnpoint.ahj(lrq.aay(node3));
        sFAISpawnpoint.aaa(SFAINavMeshGenerator$SFAINavMeshType.getType(lrq.aay(node5)));
        return sFAISpawnpoint;
    }

    private Node bit(String string) {
        Document document;
        Object object = string;
        int n = string.lastIndexOf(46);
        if (n < 0) {
            object = (String)object + ".xml";
        }
        if ((document = lrq.bfx("xml-files/object/spawnpoint/" + (String)object)) == null) {
            document = lrq.bfx("xml-files/object/spawntile/" + (String)object);
        }
        if (document == null) {
            return null;
        }
        Node node = lrq.aaa("SFSpawnPoint", (Node)document);
        return node;
    }

    private SFAISpawnpoint aab(SFAISpawnpoint sFAISpawnpoint, Node node) {
        Node node2 = lrq.aaa("SpawnPointMOBSNumber", node);
        Node node3 = lrq.aaa("SpawnPointMOBSNumberMin", node2);
        Node node4 = lrq.aaa("SpawnPointMOBSNumberMax", node2);
        int n = lrq.abd(node3);
        int n2 = lrq.abd(node4);
        sFAISpawnpoint.ary(n);
        sFAISpawnpoint.arx(n2);
        return sFAISpawnpoint;
    }
}

