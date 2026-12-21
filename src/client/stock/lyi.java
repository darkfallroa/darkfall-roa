// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lyi {
    private final nmk bimp = mub.bnhd;
    private lwx bhrq = new lwx();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bke(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bimp);
            NodeList nodeList = document.getElementsByTagName("SFResourceAttributeInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.scu();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                try {
                    afm afm2;
                    dem dem2 = this.akz(nodeList.item(i));
                    Integer n = new Integer(dem2.ubt);
                    if (map2.containsKey(n)) {
                        throw new acf("ResourceAttributeInfo for resource '" + dem2.igh() + "' already exists in ResourceAttributeInfoMap.");
                    }
                    if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ulc) && (afm2 = dem2.acx(12560)) != null) {
                        agi agi2 = (agi)afm2;
                        String string2 = agi2.aqc().replaceAll("\\s+", "");
                        SFGamelogicInfo.sdg().put(string2, n);
                    }
                    map2.put(n, dem2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of ResourceAttributeInfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void bkf(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bimp);
            NodeList nodeList = document.getElementsByTagName("ResourceVendorInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.scv();
            for (int i = 0; i < nodeList.getLength(); ++i) {
                try {
                    det det2 = this.ala(nodeList.item(i));
                    Integer n = new Integer(det2.vjt);
                    if (map2.containsKey(n)) {
                        throw new acf("ResourceVendorInfo for resource '" + det2.igv() + "' already exists in ResourceVendorInfoMap.");
                    }
                    map2.put(n, det2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of ResourceVendorInfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void bkg(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, this.bimp);
            NodeList nodeList = document.getElementsByTagName("SFWorkStationInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.scw();
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    dey dey2 = this.alb(nodeList.item(i));
                    if (map2.containsKey(dey2.vks)) {
                        throw new acf("WorkStationInfo with Key=[" + String.valueOf(dey2.vks) + "] already exists in WorkStationInfoMap.");
                    }
                    dez dez2 = dey2.vks;
                    if (dhc.aad(dez2.vkv, dez2.vkw, true) != null) {
                        throw new acf("WorkStationInfo with CraftingSkill='" + dez2.iha() + "' and WorkStationResource'" + dez2.igz() + "' already exists in WorkStationInfoMap.");
                    }
                    map2.put(dez2, dey2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of WorkStationInfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acr("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private dem akz(Node node) {
        Node node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            String string = lrq.aay(node2);
            throw new aci("Node 'SFResourceName' has invalid value: '" + string + "'");
        }
        try {
            List list = this.bhrq.aae(node, true);
            dem dem2 = new dem(n);
            dem2.aai(list.toArray(new afm[list.size()]));
            return dem2;
        }
        catch (acf acf2) {
            throw new acf("Parsing of attributes failed for resource '" + this.ResourceTree.dww(n) + "'", acf2);
        }
    }

    private det ala(Node node) {
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        int n2 = lrq.aab(node, "Quantity");
        if (n2 <= 0) {
            throw new aci("Attribute 'Quantity' has invalid value for '" + string + "'");
        }
        return new det(n, n2);
    }

    private dey alb(Node node) {
        Node node2 = lrq.aad("SFCraftingSkillName", node);
        int n = lyt.alm(node2);
        if (n <= 0) {
            throw new aci("Node 'SFCraftingSkillName' has invalid value.");
        }
        node2 = lrq.aad("SFWorkStationResourceName", node);
        int n2 = lxn.aix(node2);
        if (n2 <= 0) {
            throw new aci("Node 'SFWorkStationResourceName' has invalid value.");
        }
        dez dez2 = new dez(n, n2);
        List list = lrq.aac("SFRootResourceName", node);
        if (list.isEmpty()) {
            throw new aci("No 'SFRootResourceName' nodes found for Key=[" + String.valueOf(dez2) + "]");
        }
        int[] nArray = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            try {
                nArray[i] = lxn.aix((Node)list.get(i));
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of rootresourcename " + i + " failed for Key=[" + String.valueOf(dez2) + "]", acf2);
            }
        }
        return new dey(dez2, nArray);
    }
}

