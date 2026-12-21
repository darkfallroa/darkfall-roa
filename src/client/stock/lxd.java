// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;

public class lxd {
    public static final nmk bijy = new nmk(0, 3, 0);
    private nga bibj = ngb.sbn().dwy(0);
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public ceg aae(lqo lqo2, boolean bl) {
        String string = lqq.bfg(lqo2.getAbsolutePath());
        return this.aau(string, bl);
    }

    public ceg aau(String string, boolean bl) {
        ceg ceg2 = new ceg(true);
        this.aaa(ceg2, string, bl);
        return ceg2;
    }

    public ceg aaa(String[] stringArray, boolean bl) {
        ceg ceg2 = new ceg(true);
        for (int i = 0; i < stringArray.length; ++i) {
            this.aaa(ceg2, stringArray[i], bl);
        }
        return ceg2;
    }

    public void aaa(ceg ceg2, String[] stringArray) {
        for (int i = 0; i < stringArray.length; ++i) {
            this.aaa(ceg2, stringArray[i]);
        }
    }

    public cec bjq(String string) {
        String string2 = "xml-files/server/resource/" + string;
        Document document = lrq.bfw(string2);
        lrq.aaa(document, bijy);
        NodeList nodeList = document.getElementsByTagName("SFInventory");
        if (nodeList.getLength() == 0) {
            throw new acf("SFFile '" + string2 + "' contains no 'SFInventory' node.");
        }
        Node node = nodeList.item(0);
        String string3 = lrq.aaa(node, "ClassName");
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Attribute 'ClassName' has invalid value.");
        }
        if (!SFInventoryConstants.alt(string3)) {
            throw new aci("InventoryClassName '" + string3 + "' is invalid.");
        }
        cec cec2 = this.bjr(string3);
        if (cec2 == null) {
            throw new acf("InventoryClassName '" + string3 + "' is invalid.");
        }
        try {
            String string4 = lrq.aaa(node, "InventoryName");
            if (string4 == null || string4.trim().equals("")) {
                throw new aci("Attribute 'InventoryName' has invalid value.");
            }
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryType(string4);
            if (sFInventoryConstants$InventoryType == null) {
                throw new aci("InventoryName '" + string4 + "' is invalid.");
            }
            cec2.aac(sFInventoryConstants$InventoryType);
            if (cec2 instanceof cdx) {
                cdx cdx2 = (cdx)cec2;
                List list = lrq.aac("SFLayer", node);
                if (list.isEmpty()) {
                    throw new aci("No 'SFLayer' nodes found.");
                }
                for (int i = 0; i < list.size(); ++i) {
                    cep cep2 = this.ahw((Node)list.get(i));
                    cdx2.aaa(cep2);
                }
            }
            return cec2;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string2 + "' failed.", acf2);
        }
    }

    private void aaa(ceg ceg2, String string, boolean bl) {
        assert (ceg2 != null);
        assert (string != null);
        try {
            Object object;
            Object object2;
            Document document = lrq.bfw(string);
            lrq.aaa(document, bijy);
            NodeList nodeList = document.getElementsByTagName("SFInteractionInventory");
            if (nodeList.getLength() == 0) {
                throw new acf("SFFile '" + string + "' contains no 'SFInteractionInventory' node.");
            }
            Node node = nodeList.item(0);
            if (!bl) {
                object2 = lrq.aad("SFInventoryGUID", node);
                object = lrq.abo((Node)object2);
                if (object == null) {
                    throw new aci("Node 'SFInventoryGUID' has invalid value.");
                }
                ceg2.setGUID((SFGUID)object);
            }
            if (!(object2 = lrq.aac("SFItemRepresentation", node)).isEmpty()) {
                object = ceg2.fmi().fri();
                int n = object2.size();
                for (int i = 0; i < n; ++i) {
                    boolean bl2;
                    cen cen2 = this.aaf((Node)object2.get(i), bl);
                    if (bl) {
                        cen2.ath(this.bibj.kbu());
                    }
                    if (bl2 = ceg2.aaa((ceh)cen2, (cem)object)) continue;
                    throw new acf("ItemRepresentation " + String.valueOf(cen2.getGUID()) + " failed to be added to inventory.");
                }
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private cec bjr(String string) {
        assert (string != null);
        if (string.equalsIgnoreCase("SFInventoryPlayerServer")) {
            return new cdx();
        }
        if (string.equalsIgnoreCase("SFInventoryStorageServer")) {
            return new cef();
        }
        return null;
    }

    private cen aaf(Node node, boolean bl) {
        float f;
        Node node2;
        assert (node != null);
        SFGUID sFGUID = null;
        if (!bl && (sFGUID = lrq.abo(node2 = lrq.aad("SFGUID", node))) == null) {
            throw new aci("Node 'SFGUID' has invalid value.");
        }
        node2 = lrq.aad("SFResourceName", node);
        int n = lxn.aix(node2);
        if (n <= 0) {
            throw new aci("Node 'SFResourceName' with value '" + lrq.aay(node2) + "' is invalid.");
        }
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2 == null) {
            throw new acf("No listitem found for resource " + n);
        }
        cen cen2 = new cen();
        cen2.ath(sFGUID);
        cen2.aai(n);
        float f2 = njb2.sjg();
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        cen2.abs(f2 * (float)SFResourceConstants.brr(njb2.getType()));
        float f3 = SFResourceConstants.bcp(n);
        if (f3 < 0.0f) {
            cen2.abp(1.0f);
        }
        cen2.abp(f3);
        node2 = lrq.aaa("SFMaxQuantity", node);
        if (node2 != null) {
            f = lrq.aba(node2);
            if (f < 1.0f) {
                throw new acf("MaxQuantity of resource '" + njb2.getName() + "' is invalid.");
            }
            cen2.aym((int)f);
            cen2.akx(cen2.fbx());
        } else {
            cen2.aym(1000000000);
            cen2.akx(cen2.fbx());
        }
        node2 = lrq.aaa("SFRegenerationRate", node);
        if (node2 != null) {
            f = lrq.aba(node2);
            if (f <= 0.0f) {
                throw new acf("MaxQuantity of resource '" + njb2.getName() + "' is invalid.");
            }
            cen2.ahn(f);
        } else {
            cen2.ahn(1.0f);
        }
        node2 = lrq.aaa("SFSkin", node);
        if (node2 != null) {
            cen2.cii(lrq.aay(node2));
        }
        return cen2;
    }

    private cep ahw(Node node) {
        assert (node != null);
        String string = lrq.aaa(node, "LayerName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'LayerName' has invalid value.");
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.findLayerType(string);
        if (sFPaperdollConstants$LayerTypes == null) {
            throw new aci("LayerName '" + string + "' is invalid.");
        }
        int n = lrq.aab(node, "LayerSlotCount");
        if (n <= 0 || n > 6) {
            throw new aci("Attribute 'LayerSlotCount' has invalid value.");
        }
        ceq[] ceqArray = new ceq[n];
        int n2 = ceqArray.length;
        for (int i = 0; i < n2; ++i) {
            ceqArray[i] = new ceq();
            ceqArray[i].gpe = i;
        }
        cep cep2 = new cep();
        cep2.hdo = sFPaperdollConstants$LayerTypes;
        cep2.orl = ceqArray;
        return cep2;
    }

    private void aaa(ceg ceg2, String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFVendorServiceSkillItem.class});
        xStream.processAnnotations(SFVendorServiceSkillItem.class);
        String string2 = "";
        try {
            string2 = lqq.bex(string);
        }
        catch (Exception exception) {
            throw new acf("Exception caught.", exception);
        }
        Object object = xStream.fromXML(string2);
        assert (object instanceof SFVendorServiceSkillItem[]);
        SFVendorServiceSkillItem[] sFVendorServiceSkillItemArray = (SFVendorServiceSkillItem[])object;
        cem cem2 = ceg2.fmi().fri();
        for (int i = 0; i < sFVendorServiceSkillItemArray.length; ++i) {
            SFVendorServiceSkillItem sFVendorServiceSkillItem = sFVendorServiceSkillItemArray[i];
            cfb cfb2 = new cfb();
            cfb2.ath(this.bibj.kbu());
            int n = SFGamelogicInfo.sbz().arm(sFVendorServiceSkillItem.SkillName);
            if (n < 0) {
                throw new aci("SkillName '" + sFVendorServiceSkillItem.SkillName + "' is invalid.");
            }
            cfb2.aep(n);
            cfb2.abx(1.0f);
            SFTrainingRule sFTrainingRule = dho.byx(n);
            if (sFTrainingRule == null) {
                throw new acf("No trainingrule found for skill '" + cfb2.getSkillName() + "'");
            }
            cfb2.abs(sFTrainingRule.TrainingCost);
            boolean bl = ceg2.aaa(cfb2, cem2);
            if (bl) continue;
            throw new acf("SkillRepresentation " + String.valueOf(cfb2.getGUID()) + " failed to be added to inventory.");
        }
        nhv.aav(5, "SFInventoryParser", "[TRAIN] added " + sFVendorServiceSkillItemArray.length + " service skill(s) from " + string);
    }
}

