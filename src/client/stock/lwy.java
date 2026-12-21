// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class lwy
extends lxe {
    public static final nmk biji = new nmk(0, 1, 0);

    public void qpr() {
        String string;
        ngx ngx2 = this.ResourceTree.dxj(SFResourceConstants.ujv);
        ngx ngx3 = this.ResourceTree.aag(ngx2);
        while (ngx3 != null) {
            string = SFResourceConstants.bro(ngx3.getType());
            this.abf(ngx3.getType(), string);
            ngx3 = this.ResourceTree.aah(ngx3);
        }
        ngx2 = this.ResourceTree.dxj(SFResourceConstants.ujw);
        ngx3 = this.ResourceTree.aag(ngx2);
        while (ngx3 != null) {
            string = SFResourceConstants.bro(ngx3.getType());
            this.abf(ngx3.getType(), string);
            ngx3 = this.ResourceTree.aah(ngx3);
        }
        ngx2 = this.ResourceTree.dxj(SFResourceConstants.ujx);
        ngx3 = this.ResourceTree.aag(ngx2);
        while (ngx3 != null) {
            string = SFResourceConstants.bro(ngx3.getType());
            this.abf(ngx3.getType(), string);
            ngx3 = this.ResourceTree.aah(ngx3);
        }
        ngx2 = this.ResourceTree.dxj(SFResourceConstants.ugc);
        ngx3 = this.ResourceTree.aag(ngx2);
        while (ngx3 != null) {
            string = SFResourceConstants.brn(ngx3.getType());
            this.abe(ngx3.getType(), string);
            ngx3 = this.ResourceTree.aah(ngx3);
        }
    }

    private void abe(int n, String string) {
        String string2 = "xml-files/server/resourcecontainers/chest inventory/" + string;
        if (!lqq.bey(string2)) {
            return;
        }
        try {
            Document document = lrq.bfw(string2);
            lrq.aaa(document, biji);
            Node node = lrq.aad("XML", document);
            ddk ddk2 = new ddk();
            ddk2.ResourceType = n;
            Node node2 = lrq.aad("SFChestInventory", node);
            ddk2.tvv = this.ahx(node2);
            Map map2 = SFGamelogicInfo.sea();
            if (map2.containsKey(ddk2.ResourceType)) {
                throw new acf("ChestInventoryInfo for resource '" + ddk2.getResourceName() + "' already exists.");
            }
            map2.put(ddk2.ResourceType, ddk2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }

    private void abf(int n, String string) {
        String string2 = "xml-files/server/resourcecontainers/chest inventory/" + string;
        if (!lqq.bey(string2)) {
            return;
        }
        try {
            Document document = lrq.bfw(string2);
            lrq.aaa(document, biji);
            Node node = lrq.aad("XML", document);
            ddk ddk2 = new ddk();
            ddk2.ResourceType = n;
            Node node2 = lrq.aad("SFChestInventory", node);
            double d = lrq.aac(node2, "MaxSpawnTime");
            if (d <= 0.0) {
                throw new aci("Attribute 'MaxSpawnTime' has invalid value.");
            }
            double d2 = lrq.aac(node2, "MinSpawnTime");
            if (d2 < 0.0) {
                throw new aci("Attribute 'MinSpawnTime' has invalid value.");
            }
            if (d <= d2) {
                throw new acf("MaximumSpawnTime <= MinimumSpawnTime.");
            }
            ddk2.tvt = d * 60.0;
            ddk2.tvu = d2 * 60.0;
            ddk2.tvv = this.ahx(node2);
            Map map2 = SFGamelogicInfo.sea();
            if (map2.containsKey(ddk2.ResourceType)) {
                throw new acf("ChestInventoryInfo for resource '" + ddk2.getResourceName() + "' already exists.");
            }
            map2.put(ddk2.ResourceType, ddk2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }
}

