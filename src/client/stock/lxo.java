// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class lxo
extends lxe {
    public static final nmk bilc = new nmk(0, 1, 0);

    public lxo() {
    }

    public lxo(lwx lwx2) {
        super(lwx2);
    }

    public void qpy() {
        ngx ngx2 = this.ResourceTree.dxj(SFResourceConstants.ulz);
        String string = SFResourceConstants.brp(ngx2.getType());
        this.abi(ngx2.getType(), string);
        ngx ngx3 = this.ResourceTree.aag(ngx2);
        while (ngx3 != null) {
            string = SFResourceConstants.brp(ngx3.getType());
            this.abi(ngx3.getType(), string);
            ngx3 = this.ResourceTree.aah(ngx3);
        }
    }

    private void bjy(String string) {
        int n = SFResourceConstants.aqa(string);
        if (n <= 0) {
            throw new ach("File '" + string + "' has invalid name.");
        }
        this.abi(n, string);
    }

    private void abi(int n, String string) {
        String string2 = "xml-files/server/resourcecontainers/treasure map inventory/" + string;
        try {
            Map map2;
            Document document = lrq.bfw(string2);
            lrq.aaa(document, bilc);
            Node node = lrq.aad("XML", document);
            dev dev2 = new dev();
            dev2.ResourceType = n;
            Node node2 = lrq.aaa("SFTreasureMapInventory", node);
            if (node2 != null) {
                dev2.vjy = this.ahx(node2);
            }
            if ((map2 = SFGamelogicInfo.sdm()).containsKey(dev2.ResourceType)) {
                throw new acf("TreasureMapInventoryInfo for resource '" + dev2.getResourceName() + "' already exists.");
            }
            map2.put(dev2.ResourceType, dev2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }
}

