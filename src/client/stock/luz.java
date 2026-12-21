// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawntile;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class luz {
    private static String biu(String string) {
        Object object = string;
        int n = ((String)object).lastIndexOf(46);
        if (n < 0) {
            object = (String)object + ".xml";
        }
        return "xml-files/object/spawntile/" + (String)object;
    }

    private static boolean biv(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (SFGamelogicInfo.sda().containsKey(n)) {
            return true;
        }
        try {
            lxn.bjx(string);
        }
        catch (acf acf2) {
            nhv.aav(5, "SFSpawnTileTemplateParser", "loadResource() WildlifeInfo of resource '" + string + "' could not be loaded.");
            nhv.aad("SFSpawnTileTemplateParser", acf2);
            return false;
        }
        return true;
    }

    public static cgf biw(String string) {
        nhv.aav(5, "SFSpawnTileTemplateParser", string);
        assert (false);
        return null;
    }

    public static cgf aah(String string, SFGUID sFGUID) {
        if (string == null) {
            return luz.biw("FileName is null");
        }
        String string2 = luz.biu(string);
        Document document = lrq.bfx(string2);
        if (document == null) {
            return luz.biw("Cannot load document: " + string2);
        }
        Node node = lrq.aaa("SFSpawnTile", (Node)document);
        if (node == null) {
            return luz.biw("Cannot find root node");
        }
        String string3 = lrq.aay(lrq.aaa("SpawnTileName", node));
        if (string3 == null) {
            return luz.biw("Cannot find spawntile name");
        }
        int n = lrq.abd(lrq.aaa("SpawnTileMaxNum", node));
        if (n == 0) {
            return luz.biw("Maximum number of spawns missing or zero");
        }
        Node node2 = lrq.aaa("RespawnIndividualDelay", node);
        if (node2 == null) {
            return luz.biw("Cannot find respawn delay node");
        }
        Node node3 = lrq.aaa("SpawnPointRespawnIndividualDelayMin", node2);
        Node node4 = lrq.aaa("SpawnPointRespawnIndividualDelayMax", node2);
        if (node3 == null || node4 == null) {
            return luz.biw("Respawn delay node corrupted");
        }
        float f = lrq.aba(node3);
        float f2 = lrq.aba(node4);
        Node node5 = lrq.aaa("ResourceSpawnList", node);
        if (node5 == null) {
            return luz.biw("Cannot find resource spawn list");
        }
        List list = lrq.aac("ResourceSpawn", node5);
        if (list.size() == 0) {
            return luz.biw("Resource spawn list is empty");
        }
        Node node6 = lrq.aaa("RadiusAroundBank", node);
        if (node6 == null) {
            return luz.biw("Radius around bank nodde corrupted");
        }
        float f3 = lrq.aba(node6);
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        for (int i = 0; i < list.size(); ++i) {
            Node node7 = (Node)list.get(i);
            Node node8 = lrq.aaa("SFResourceName", node7);
            Node node9 = lrq.aaa("SpawnPointResourceSpawnProbability", node7);
            if (node8 == null || node9 == null) {
                return luz.biw("Resource spawn list is corrupted");
            }
            String string4 = lrq.aay(node8);
            int n2 = lrq.abd(node9);
            if (!luz.biv(string4)) {
                return null;
            }
            hashMap.put(string4, new Integer(n2));
        }
        SFAISpawntile sFAISpawntile = new SFAISpawntile(string3, hashMap, n, f, f2, f3);
        sFAISpawntile.setGUID(sFGUID);
        return sFAISpawntile;
    }

    public static float bix(String string) {
        if (string == null) {
            return -1.0f;
        }
        String string2 = luz.biu(string);
        Document document = lrq.bfx(string2);
        if (document == null) {
            return -1.0f;
        }
        Node node = lrq.aaa("SFSpawnTile", (Node)document);
        if (node == null) {
            return -1.0f;
        }
        float f = lrq.aba(lrq.aaa("RadiusAroundBank", node));
        return f;
    }

    public static int biy(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = luz.biu(string);
        Document document = lrq.bfx(string2);
        if (document == null) {
            return -1;
        }
        Node node = lrq.aaa("SFSpawnTile", (Node)document);
        if (node == null) {
            return -1;
        }
        int n = lrq.abd(lrq.aaa("SpawnTileMaxNum", node));
        return n;
    }
}

