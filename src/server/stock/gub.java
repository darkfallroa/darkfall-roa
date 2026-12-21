// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class gub {
    private static String kQ(String string) {
        String string2 = string;
        int n2 = string2.lastIndexOf(46);
        if (n2 < 0) {
            string2 = string2 + ".xml";
        }
        return "xml-files/object/spawntile/" + string2;
    }

    private static boolean kR(String string) {
        int n2 = hsj.bvJ().getType(string);
        if (hsj.bwm().containsKey(n2)) {
            return true;
        }
        try {
            keo.qh(string);
        }
        catch (iyg iyg2) {
            dkh.c(5, "SFSpawnTileTemplateParser", "loadResource() WildlifeInfo of resource '" + string + "' could not be loaded.");
            dkh.log("SFSpawnTileTemplateParser", iyg2);
            return false;
        }
        return true;
    }

    public static esw kS(String string) {
        dkh.c(5, "SFSpawnTileTemplateParser", string);
        assert (false);
        return null;
    }

    public static esw d(String string, SFGUID sFGUID) {
        if (string == null) {
            return gub.kS("FileName is null");
        }
        String string2 = gub.kQ(string);
        Document document = jqv.pL(string2);
        if (document == null) {
            return gub.kS("Cannot load document: " + string2);
        }
        Node node = jqv.f("SFSpawnTile", document);
        if (node == null) {
            return gub.kS("Cannot find root node");
        }
        String string3 = jqv.dJ(jqv.f("SpawnTileName", node));
        if (string3 == null) {
            return gub.kS("Cannot find spawntile name");
        }
        int n2 = jqv.dO(jqv.f("SpawnTileMaxNum", node));
        if (n2 == 0) {
            return gub.kS("Maximum number of spawns missing or zero");
        }
        Node node2 = jqv.f("RespawnIndividualDelay", node);
        if (node2 == null) {
            return gub.kS("Cannot find respawn delay node");
        }
        Node node3 = jqv.f("SpawnPointRespawnIndividualDelayMin", node2);
        Node node4 = jqv.f("SpawnPointRespawnIndividualDelayMax", node2);
        if (node3 == null || node4 == null) {
            return gub.kS("Respawn delay node corrupted");
        }
        float f2 = jqv.dL(node3);
        float f3 = jqv.dL(node4);
        Node node5 = jqv.f("ResourceSpawnList", node);
        if (node5 == null) {
            return gub.kS("Cannot find resource spawn list");
        }
        List list = jqv.h("ResourceSpawn", node5);
        if (list.size() == 0) {
            return gub.kS("Resource spawn list is empty");
        }
        Node node6 = jqv.f("RadiusAroundBank", node);
        if (node6 == null) {
            return gub.kS("Radius around bank nodde corrupted");
        }
        float f4 = jqv.dL(node6);
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            Node node7 = (Node)list.get(i2);
            Node node8 = jqv.f("SFResourceName", node7);
            Node node9 = jqv.f("SpawnPointResourceSpawnProbability", node7);
            if (node8 == null || node9 == null) {
                return gub.kS("Resource spawn list is corrupted");
            }
            String string4 = jqv.dJ(node8);
            int n3 = jqv.dO(node9);
            if (!gub.kR(string4)) {
                return null;
            }
            hashMap.put(string4, new Integer(n3));
        }
        lhm lhm2 = new lhm(string3, hashMap, n2, f2, f3, f4);
        lhm2.setGUID(sFGUID);
        return lhm2;
    }

    public static float kT(String string) {
        if (string == null) {
            return -1.0f;
        }
        String string2 = gub.kQ(string);
        Document document = jqv.pL(string2);
        if (document == null) {
            return -1.0f;
        }
        Node node = jqv.f("SFSpawnTile", document);
        if (node == null) {
            return -1.0f;
        }
        float f2 = jqv.dL(jqv.f("RadiusAroundBank", node));
        return f2;
    }

    public static int kU(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = gub.kQ(string);
        Document document = jqv.pL(string2);
        if (document == null) {
            return -1;
        }
        Node node = jqv.f("SFSpawnTile", document);
        if (node == null) {
            return -1;
        }
        int n2 = jqv.dO(jqv.f("SpawnTileMaxNum", node));
        return n2;
    }
}

