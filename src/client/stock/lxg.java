// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lxg
extends lxe {
    public static final nmk bikd = new nmk(0, 1, 0);

    public void qpv() {
        File file = new File(SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/monster inventory/");
        String[] stringArray = file.list();
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                if (!stringArray[i].endsWith(".xml")) continue;
                this.bjs(stringArray[i]);
                continue;
            }
            catch (acf acf2) {
                // empty catch block
            }
        }
    }

    public void dlz(int n) {
        if (!this.ResourceTree.adz(n, SFResourceConstants.ucn)) {
            throw new ach("Resource '" + this.ResourceTree.dww(n) + "' is not a monster.");
        }
        String string = SFResourceConstants.bse(n);
        this.abg(n, string);
    }

    public deb fsf(int n) {
        if (!this.ResourceTree.adz(n, SFResourceConstants.ucn)) {
            throw new ach("Resource '" + this.ResourceTree.dww(n) + "' is not a monster.");
        }
        String string = SFResourceConstants.bse(n);
        return this.adm(n, string);
    }

    public deb bjs(String string) {
        int n = SFResourceConstants.aqb(string);
        if (n <= 0) {
            throw new ach("File '" + string + "' has invalid name.");
        }
        this.abg(n, string);
        return (deb)SFGamelogicInfo.sdk().get(n);
    }

    private void abg(int n, String string) {
        deb deb2 = this.adm(n, string);
        String string2 = "xml-files/server/resourcecontainers/monster inventory/" + string;
        try {
            Map map2 = SFGamelogicInfo.sdk();
            if (map2.containsKey(deb2.ResourceType)) {
                throw new acf("MonsterInventoryInfo for resource '" + deb2.getResourceName() + "' already exists.");
            }
            map2.put(deb2.ResourceType, deb2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }

    private deb adm(int n, String string) {
        String string2 = "xml-files/server/resourcecontainers/monster inventory/" + string;
        try {
            Node node;
            Document document = lrq.bfw(string2);
            lrq.aaa(document, bikd);
            Node node2 = lrq.aad("XML", document);
            deb deb2 = new deb();
            deb2.ResourceType = n;
            Node node3 = lrq.aaa("MaxPlayerCount", node2);
            if (node3 != null && lrq.aae(node3, "Quantity")) {
                int n2 = lrq.aab(node3, "Quantity");
                if (n2 < 1) {
                    throw new aci("Parsing Attribute 'Quantity' failed, has invalid value for MaxPlayerCount.");
                }
                deb2.uav = n2;
            }
            if ((node = lrq.aaa("SFLootInventory", node2)) != null) {
                deb2.uat = this.ahx(node);
            }
            if ((node = lrq.aaa("SFRandomPlayerItems", node2)) != null) {
                deb2.uax = this.ahx(node);
            }
            if ((node = lrq.aaa("SFLootInventoryPlayer", node2)) != null) {
                deb2.uaw = this.ahx(node);
            }
            return deb2;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }
}

