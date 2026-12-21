// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.SFTileRatingConstraint;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lxi {
    public static final nmk bikf = new nmk(0, 1, 0);
    private static final String bikg = "SFObeliskLoot";
    private static final String bikh = "TileConstraint";
    private lxe bijh;

    public void qpx() {
        this.bijh = new lxe();
        File file = new File(SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/obelisk inventory/");
        String[] stringArray = file.list();
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                if (!stringArray[i].endsWith(".xml")) continue;
                this.bjt(stringArray[i]);
                continue;
            }
            catch (acf acf2) {
                nhv.acz("SFObeliskInventoryInfoParser", acf2.getMessage());
            }
        }
    }

    public void bjt(String string) {
        int n = SFResourceConstants.apz(string);
        if (n <= 0) {
            throw new ach("File '" + string + "' has invalid name.");
        }
        this.abh(n, string);
    }

    private void abh(int n, String string) {
        String string2 = "xml-files/server/resourcecontainers/obelisk inventory/" + string;
        try {
            Document document = lrq.bfw(string2);
            lrq.aaa(document, bikf);
            Node node = lrq.aad("XML", document);
            dee dee2 = new dee();
            dee2.ResourceType = n;
            Map map2 = SFGamelogicInfo.sdn();
            if (map2.containsKey(dee2.ResourceType)) {
                throw new acf("ObeliskInventoryInfo for resource '" + dee2.getResourceName() + "' already exists.");
            }
            List list = lrq.aac(bikg, node);
            for (Node node2 : list) {
                NamedNodeMap namedNodeMap = node2.getAttributes();
                String string3 = namedNodeMap.getNamedItem(bikh).getNodeValue();
                SFTileRatingConstraint sFTileRatingConstraint = SFTileRatingConstraint.valueOf(string3);
                if (dee2.ubf.containsKey((Object)sFTileRatingConstraint)) {
                    throw new acf("Obelisk inventory info cannot have multiple entries with the same tile constraint!");
                }
                List list2 = this.bijh.ahx(node2);
                if (list2 == null || list2.size() == 0) {
                    throw new acf("Obelisk inventory info item list cannot be null or empty!");
                }
                dee2.ubf.put(sFTileRatingConstraint, list2);
            }
            map2.put(dee2.ResourceType, dee2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }
}

