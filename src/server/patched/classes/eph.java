// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.HierarchicalStreamDriver;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;

public class eph {
    public static final hhc eln = new hhc(0, 3, 0);
    private fro fuJ = lp.hR().aO(0);
    private static dux ResourceTree = hsj.bvJ();

    public hzz d(jtz jtz2, boolean bl) {
        String string = kqo.qO((String)jtz2.getAbsolutePath());
        return this.j(string, bl);
    }

    public hzz j(String string, boolean bl) {
        hzz hzz2 = new hzz(true);
        this.a(hzz2, string, bl);
        return hzz2;
    }

    public hzz a(String[] stringArray, boolean bl) {
        hzz hzz2 = new hzz(true);
        for (int i = 0; i < stringArray.length; ++i) {
            this.a(hzz2, stringArray[i], bl);
        }
        return hzz2;
    }

    public void a(hzz hzz2, String[] stringArray) {
        for (int i = 0; i < stringArray.length; ++i) {
            this.a(hzz2, stringArray[i]);
        }
    }

    public gxu il(String string) {
        String string2 = "xml-files/server/resource/" + string;
        Document document = jqv.pK((String)string2);
        jqv.c((Document)document, (hhc)eln);
        NodeList nodeList = document.getElementsByTagName("SFInventory");
        if (nodeList.getLength() == 0) {
            throw new iyg("SFFile '" + string2 + "' contains no '" + "SFInventory" + "' node.");
        }
        Node node = nodeList.item(0);
        String string3 = jqv.e((Node)node, (String)"ClassName");
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Attribute 'ClassName' has invalid value.");
        }
        if (!gsr.kM(string3)) {
            throw new fwd("InventoryClassName '" + string3 + "' is invalid.");
        }
        gxu gxu2 = this.im(string3);
        if (gxu2 == null) {
            throw new iyg("InventoryClassName '" + string3 + "' is invalid.");
        }
        try {
            String string4 = jqv.e((Node)node, (String)"InventoryName");
            if (string4 == null || string4.trim().equals("")) {
                throw new fwd("Attribute 'InventoryName' has invalid value.");
            }
            SFInventoryConstants.InventoryType inventoryType = SFInventoryConstants.InventoryType.getInventoryType((String)string4);
            if (inventoryType == null) {
                throw new fwd("InventoryName '" + string4 + "' is invalid.");
            }
            gxu2.d(inventoryType);
            if (gxu2 instanceof jua) {
                jua jua2 = (jua)gxu2;
                List list = jqv.h((String)"SFLayer", (Node)node);
                if (list.isEmpty()) {
                    throw new fwd("No 'SFLayer' nodes found.");
                }
                for (int i = 0; i < list.size(); ++i) {
                    gan gan2 = this.bn((Node)list.get(i));
                    jua2.a(gan2);
                }
            }
            return gxu2;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", (Throwable)iyg2);
        }
    }

    private void a(hzz hzz2, String string, boolean bl) {
        assert (hzz2 != null);
        assert (string != null);
        try {
            SFGUID sFGUID;
            Object object;
            Document document = jqv.pK((String)string);
            jqv.c((Document)document, (hhc)eln);
            NodeList nodeList = document.getElementsByTagName("SFInteractionInventory");
            if (nodeList.getLength() == 0) {
                throw new iyg("SFFile '" + string + "' contains no '" + "SFInteractionInventory" + "' node.");
            }
            Node node = nodeList.item(0);
            if (!bl) {
                object = jqv.i((String)"SFInventoryGUID", (Node)node);
                sFGUID = jqv.dZ((Node)object);
                if (sFGUID == null) {
                    throw new fwd("Node 'SFInventoryGUID' has invalid value.");
                }
                hzz2.setGUID(sFGUID);
            }
            if (!(object = jqv.h((String)"SFItemRepresentation", (Node)node)).isEmpty()) {
                sFGUID = hzz2.ccW().api();
                int n = object.size();
                for (int i = 0; i < n; ++i) {
                    boolean bl2;
                    jzy jzy2 = this.b((Node)object.get(i), bl);
                    if (bl) {
                        jzy2.setGUID(this.fuJ.DT());
                    }
                    if (bl2 = hzz2.a((jyq)jzy2, (aji)sFGUID)) continue;
                    throw new iyg("ItemRepresentation " + jzy2.getGUID() + " failed to be added to inventory.");
                }
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", (Throwable)iyg2);
        }
    }

    private gxu im(String string) {
        assert (string != null);
        if (string.equalsIgnoreCase("SFInventoryPlayerServer")) {
            return new jua();
        }
        if (string.equalsIgnoreCase("SFInventoryStorageServer")) {
            return new le();
        }
        return null;
    }

    private jzy b(Node node, boolean bl) {
        float f;
        Node node2;
        assert (node != null);
        SFGUID sFGUID = null;
        if (!bl && (sFGUID = jqv.dZ((Node)(node2 = jqv.i((String)"SFGUID", (Node)node)))) == null) {
            throw new fwd("Node 'SFGUID' has invalid value.");
        }
        node2 = jqv.i((String)"SFResourceName", (Node)node);
        int n = keo.es((Node)node2);
        if (n <= 0) {
            throw new fwd("Node 'SFResourceName' with value '" + jqv.dJ((Node)node2) + "' is invalid.");
        }
        cex cex2 = (cex)ResourceTree.pi(n);
        if (cex2 == null) {
            throw new iyg("No listitem found for resource " + n);
        }
        jzy jzy2 = new jzy();
        jzy2.setGUID(sFGUID);
        jzy2.S(n);
        float f2 = cex2.acZ();
        if (f2 <= 0.0f) {
            f2 = 1.0f;
        }
        jzy2.al(f2 * (float)lft.Jm(cex2.getType()));
        jzy2.wbGoldPrice = DfWorldVendorPrices.read(node);
        jzy jzy3 = jzy2;
        jzy3.al(DfWorldVendorPrices.effective(jzy3.mV(), jzy2.wbGoldPrice));
        float f3 = lft.yb(n);
        if (f3 < 0.0f) {
            jzy2.setWeight(1.0f);
        }
        jzy2.setWeight(f3);
        node2 = jqv.f((String)"SFMaxQuantity", (Node)node);
        if (node2 != null) {
            f = jqv.dL((Node)node2);
            if (f < 1.0f) {
                throw new iyg("MaxQuantity of resource '" + cex2.getName() + "' is invalid.");
            }
            jzy2.nK((int)f);
            jzy2.aa(jzy2.apE());
        } else {
            jzy2.nK(1000000000);
            jzy2.aa(jzy2.apE());
        }
        node2 = jqv.f((String)"SFRegenerationRate", (Node)node);
        if (node2 != null) {
            f = jqv.dL((Node)node2);
            if (f <= 0.0f) {
                throw new iyg("MaxQuantity of resource '" + cex2.getName() + "' is invalid.");
            }
            jzy2.iW(f);
        } else {
            jzy2.iW(1.0f);
        }
        return jzy2;
    }

    private gan bn(Node node) {
        assert (node != null);
        String string = jqv.e((Node)node, (String)"LayerName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'LayerName' has invalid value.");
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.findLayerType(string);
        if (sFPaperdollConstants$LayerTypes == null) {
            throw new fwd("LayerName '" + string + "' is invalid.");
        }
        int n = jqv.f((Node)node, (String)"LayerSlotCount");
        if (n <= 0 || n > 6) {
            throw new fwd("Attribute 'LayerSlotCount' has invalid value.");
        }
        kgb[] kgbArray = new kgb[n];
        int n2 = kgbArray.length;
        for (int i = 0; i < n2; ++i) {
            kgbArray[i] = new kgb();
            kgbArray[i].cRt = i;
        }
        gan gan2 = new gan();
        gan2.br = sFPaperdollConstants$LayerTypes;
        gan2.hbX = kgbArray;
        return gan2;
    }

    private void a(hzz hzz2, String string) {
        XStream xStream = new XStream((HierarchicalStreamDriver)new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases((XStream)xStream, (Class[])new Class[]{SFVendorServiceSkillItem.class});
        String string2 = "";
        try {
            string2 = kqo.qF((String)string);
        }
        catch (Exception exception) {
            throw new iyg("Exception caught.", (Throwable)exception);
        }
        Object object = xStream.fromXML(string2);
        assert (object instanceof SFVendorServiceSkillItem[]);
        SFVendorServiceSkillItem[] sFVendorServiceSkillItemArray = (SFVendorServiceSkillItem[])object;
        aji aji2 = hzz2.ccW().api();
        for (int i = 0; i < sFVendorServiceSkillItemArray.length; ++i) {
            SFVendorServiceSkillItem sFVendorServiceSkillItem = sFVendorServiceSkillItemArray[i];
            hha hha2 = new hha();
            hha2.setGUID(this.fuJ.DT());
            int n = hsj.bvK().getType(sFVendorServiceSkillItem.SkillName);
            if (n < 0) {
                throw new fwd("SkillName '" + sFVendorServiceSkillItem.SkillName + "' is invalid.");
            }
            hha2.au(n);
            hha2.cq(1.0f);
            SFTrainingRule sFTrainingRule = lji.Lk((int)n);
            if (sFTrainingRule == null) {
                throw new iyg("No trainingrule found for skill '" + hha2.getSkillName() + "'");
            }
            hha2.al(sFTrainingRule.TrainingCost);
            boolean bl = hzz2.a((jyq)hha2, aji2);
            if (bl) continue;
            throw new iyg("SkillRepresentation " + hha2.getGUID() + " failed to be added to inventory.");
        }
    }
}

