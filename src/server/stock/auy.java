// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFGUID;

public class auy {
    private final String bjQ = "xml-files/object/spawnpoint/";
    private final String bjR = "xml-files/object/spawntile/";

    public SFGUID cL(String string) {
        Node node = this.cO(string);
        if (node == null) {
            return null;
        }
        Node node2 = jqv.f("Guid", node);
        if (node2 == null) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() GUID Missing.Corrupted " + string);
            return null;
        }
        return jqv.dZ(node2);
    }

    public String cM(String string) {
        Node node = this.cO(string);
        if (node == null) {
            return null;
        }
        Node node2 = jqv.f("SpawnPointName", node);
        if (node2 == null) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Name Missing.Corrupted " + string);
            return null;
        }
        return jqv.dJ(node2);
    }

    public eal cN(String string) {
        Node node = this.cO(string);
        eal eal2 = new eal();
        this.a(eal2, node);
        this.b(eal2, node);
        return eal2;
    }

    private eal a(eal eal2, Node node) {
        Node node2;
        Node node3;
        Node node4;
        List list;
        Node node5 = jqv.f("SpawnPointName", node);
        if (node5 == null) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Name Missing.Corrupted " + eal2);
            return null;
        }
        eal2.setName(jqv.dJ(node5));
        Node node6 = jqv.f("Radius", node);
        if (node6 == null) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Radius Missing.Corrupted " + eal2);
            return null;
        }
        eal2.setRadius(jqv.dL(node6));
        Node node7 = jqv.f("RespawnIndividualDelay", node);
        if (node7 == null) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() RESPAWN_INDIVIDUAL_DELAY Missing.Corrupted " + eal2);
            return null;
        }
        Node node8 = jqv.f("SpawnPointRespawnIndividualDelayMin", node7);
        if (node8 == null) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() RESPAWN_INDIVIDUAL_DELAY_MIN Missing.Corrupted " + eal2);
            return null;
        }
        Node node9 = jqv.f("SpawnPointRespawnIndividualDelayMax", node7);
        if (node9 == null) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() RESPAWN_INDIVIDUAL_DELAY_MAX Missing.Corrupted " + eal2);
            return null;
        }
        float f2 = jqv.dL(node8);
        float f3 = jqv.dL(node9);
        eal2.fr(f2);
        eal2.fq(f3);
        Node node10 = jqv.f("SpawnPointRevengeMemory", node);
        if (node10 != null) {
            eal2.an(jqv.dN(node10));
        }
        if ((list = jqv.h("ResourceSpawn", node4 = jqv.f("ResourceSpawnList", node))).size() == 0) {
            assert (false);
            dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Spawn List Corrupted.");
            return null;
        }
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            node3 = (Node)list.get(i2);
            node2 = jqv.f("SFResourceName", node3);
            Node node11 = jqv.f("SpawnPointResourceSpawnProbability", node3);
            if (node4 == null || node3 == null || node2 == null || node11 == null) {
                assert (false);
                dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() Spawn List Corrupted.");
                return null;
            }
            String string = jqv.dJ(node2);
            int n2 = jqv.dO(node11);
            int n3 = hsj.bvJ().getType(string);
            if (!hsj.bwl().containsKey(n3)) {
                try {
                    keo.qg(string);
                }
                catch (iyg iyg2) {
                    dkh.c(5, "SFSpawnPointTemplateParser", "getCommonAttributes() MonsterInfo of resource '" + string + "' could not be loaded.");
                    dkh.log("SFSpawnPointTemplateParser", iyg2);
                }
            }
            hashMap.put(string, new Integer(n2));
        }
        eal2.k(hashMap);
        Node node12 = jqv.f("SFNavMesh", node);
        node3 = jqv.f("SpawnPointNavMeshName", node12);
        node2 = jqv.f("SpawnPointNavMeshType", node12);
        eal2.hI(jqv.dJ(node3));
        eal2.b(SFAINavMeshGenerator$SFAINavMeshType.getType(jqv.dJ(node2)));
        return eal2;
    }

    private Node cO(String string) {
        Document document;
        String string2 = string;
        int n2 = string.lastIndexOf(46);
        if (n2 < 0) {
            string2 = string2 + ".xml";
        }
        if ((document = jqv.pL("xml-files/object/spawnpoint/" + string2)) == null) {
            document = jqv.pL("xml-files/object/spawntile/" + string2);
        }
        if (document == null) {
            return null;
        }
        Node node = jqv.f("SFSpawnPoint", document);
        return node;
    }

    private eal b(eal eal2, Node node) {
        Node node2 = jqv.f("SpawnPointMOBSNumber", node);
        Node node3 = jqv.f("SpawnPointMOBSNumberMin", node2);
        Node node4 = jqv.f("SpawnPointMOBSNumberMax", node2);
        int n2 = jqv.dO(node3);
        int n3 = jqv.dO(node4);
        eal2.pI(n2);
        eal2.pH(n3);
        return eal2;
    }
}

