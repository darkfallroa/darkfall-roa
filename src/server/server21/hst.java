


import java.io.File;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class hst
extends lnz {
    public static final hhc ly = new hhc(0, 1, 0);

    public void bwW() {
        File file = new File(hip.igT + "xml-files/server/resourcecontainers/monster inventory/");
        String[] stringArray = file.list();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            try {
                if (!stringArray[i2].endsWith(".xml")) continue;
                this.mE(stringArray[i2]);
                continue;
            }
            catch (iyg iyg2) {

            }
        }
    }

    public void AP(int n2) throws iyg {
        if (!this.ResourceTree.isDescendant(n2, lft.kYd)) {
            throw new cml("Resource '" + this.ResourceTree.getName(n2) + "' is not a monster.");
        }
        String string = lft.Jw(n2);
        this.D(n2, string);
    }

    public csg mE(String string) throws iyg {
        int n2 = lft.rw(string);
        if (n2 <= 0) {
            throw new cml("File '" + string + "' has invalid name.");
        }
        this.D(n2, string);
        return (csg)hsj.bwv().get(n2);
    }

    private void D(int n2, String string) throws iyg {


        if ("roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            Object existing=hsj.bwv().get(n2);
            if(existing instanceof csg && ((csg)existing).ResourceType==n2)return;
        }
        String string2 = "xml-files/server/resourcecontainers/monster inventory/" + string;
        try {
            Document document = jqv.pK(string2);
            jqv.c(document, ly);
            Node node = jqv.i("XML", document);
            csg csg2 = new csg();
            csg2.ResourceType = n2;
            Node node2 = jqv.f("SFLootInventory", node);
            if (node2 != null) {
                csg2.dYz = this.eQ(node2);
            }
            node2 = jqv.i("SFSkinningInventory", node);
            csg2.dYA = this.eQ(node2);
            Map map2 = hsj.bwv();
            if (map2.containsKey(csg2.ResourceType)) {
                throw new iyg("MonsterInventoryInfo for resource '" + csg2.getResourceName() + "' already exists.");
            }
            map2.put(csg2.ResourceType, csg2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
    }
}
