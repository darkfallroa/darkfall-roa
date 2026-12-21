// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.gui.darkfall.object.npc.SFVendorServiceSkillItem;

public class eph {
    public static final hhc eln = new hhc(0, 3, 0);
    private fro fuJ = lp.hR().aO(0);
    private static dux ResourceTree = hsj.bvJ();

    public hzz d(jtz jtz2, boolean bl2) {
        String string = kqo.qO(jtz2.getAbsolutePath());
        return this.j(string, bl2);
    }

    public hzz j(String string, boolean bl2) {
        hzz hzz2 = new hzz(true);
        this.a(hzz2, string, bl2);
        return hzz2;
    }

    public hzz a(String[] stringArray, boolean bl2) {
        hzz hzz2 = new hzz(true);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            this.a(hzz2, stringArray[i2], bl2);
        }
        return hzz2;
    }

    public void a(hzz hzz2, String[] stringArray) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            this.a(hzz2, stringArray[i2]);
        }
    }

    public gxu il(String string) {
        String string2 = "xml-files/server/resource/" + string;
        Document document = jqv.pK(string2);
        jqv.c(document, eln);
        NodeList nodeList = document.getElementsByTagName("SFInventory");
        if (nodeList.getLength() == 0) {
            throw new iyg("SFFile '" + string2 + "' contains no '" + "SFInventory" + "' node.");
        }
        Node node = nodeList.item(0);
        String string3 = jqv.e(node, "ClassName");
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
            String string4 = jqv.e(node, "InventoryName");
            if (string4 == null || string4.trim().equals("")) {
                throw new fwd("Attribute 'InventoryName' has invalid value.");
            }
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryType(string4);
            if (sFInventoryConstants$InventoryType == null) {
                throw new fwd("InventoryName '" + string4 + "' is invalid.");
            }
            gxu2.d(sFInventoryConstants$InventoryType);
            if (gxu2 instanceof jua) {
                jua jua2 = (jua)gxu2;
                List list = jqv.h("SFLayer", node);
                if (list.isEmpty()) {
                    throw new fwd("No 'SFLayer' nodes found.");
                }
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    gan gan2 = this.bn((Node)list.get(i2));
                    jua2.a(gan2);
                }
            }
            return gxu2;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string2 + "' failed.", iyg2);
        }
    }

    private void a(hzz hzz2, String string, boolean bl2) {
        assert (hzz2 != null);
        assert (string != null);
        try {
            Object object;
            Object object2;
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            NodeList nodeList = document.getElementsByTagName("SFInteractionInventory");
            if (nodeList.getLength() == 0) {
                throw new iyg("SFFile '" + string + "' contains no '" + "SFInteractionInventory" + "' node.");
            }
            Node node = nodeList.item(0);
            if (!bl2) {
                object2 = jqv.i("SFInventoryGUID", node);
                object = jqv.dZ((Node)object2);
                if (object == null) {
                    throw new fwd("Node 'SFInventoryGUID' has invalid value.");
                }
                hzz2.setGUID((SFGUID)object);
            }
            if (!(object2 = jqv.h("SFItemRepresentation", node)).isEmpty()) {
                object = hzz2.ccW().api();
                int n2 = object2.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    boolean bl3;
                    jzy jzy2 = this.b((Node)object2.get(i2), bl2);
                    if (bl2) {
                        jzy2.setGUID(this.fuJ.DT());
                    }
                    if (bl3 = hzz2.a((jyq)jzy2, (aji)object)) continue;
                    throw new iyg("ItemRepresentation " + jzy2.getGUID() + " failed to be added to inventory.");
                }
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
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

    private jzy b(Node node, boolean bl2) {
        float f2;
        Node node2;
        assert (node != null);
        SFGUID sFGUID = null;
        if (!bl2 && (sFGUID = jqv.dZ(node2 = jqv.i("SFGUID", node))) == null) {
            throw new fwd("Node 'SFGUID' has invalid value.");
        }
        node2 = jqv.i("SFResourceName", node);
        int n2 = keo.es(node2);
        if (n2 <= 0) {
            throw new fwd("Node 'SFResourceName' with value '" + jqv.dJ(node2) + "' is invalid.");
        }
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            throw new iyg("No listitem found for resource " + n2);
        }
        jzy jzy2 = new jzy();
        jzy2.setGUID(sFGUID);
        jzy2.S(n2);
        float f3 = cex2.acZ();
        if (f3 <= 0.0f) {
            f3 = 1.0f;
        }
        jzy2.al(f3 * (float)lft.Jm(cex2.getType()));
        float f4 = lft.yb(n2);
        if (f4 < 0.0f) {
            jzy2.setWeight(1.0f);
        }
        jzy2.setWeight(f4);
        node2 = jqv.f("SFMaxQuantity", node);
        if (node2 != null) {
            f2 = jqv.dL(node2);
            if (f2 < 1.0f) {
                throw new iyg("MaxQuantity of resource '" + cex2.getName() + "' is invalid.");
            }
            jzy2.nK((int)f2);
            jzy2.aa(jzy2.apE());
        } else {
            jzy2.nK(1000000000);
            jzy2.aa(jzy2.apE());
        }
        node2 = jqv.f("SFRegenerationRate", node);
        if (node2 != null) {
            f2 = jqv.dL(node2);
            if (f2 <= 0.0f) {
                throw new iyg("MaxQuantity of resource '" + cex2.getName() + "' is invalid.");
            }
            jzy2.iW(f2);
        } else {
            jzy2.iW(1.0f);
        }
        return jzy2;
    }

    private gan bn(Node node) {
        assert (node != null);
        String string = jqv.e(node, "LayerName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'LayerName' has invalid value.");
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.findLayerType(string);
        if (sFPaperdollConstants$LayerTypes == null) {
            throw new fwd("LayerName '" + string + "' is invalid.");
        }
        int n2 = jqv.f(node, "LayerSlotCount");
        if (n2 <= 0 || n2 > 6) {
            throw new fwd("Attribute 'LayerSlotCount' has invalid value.");
        }
        kgb[] kgbArray = new kgb[n2];
        int n3 = kgbArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            kgbArray[i2] = new kgb();
            kgbArray[i2].cRt = i2;
        }
        gan gan2 = new gan();
        gan2.br = sFPaperdollConstants$LayerTypes;
        gan2.hbX = kgbArray;
        return gan2;
    }

    private void a(hzz hzz2, String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFVendorServiceSkillItem.class);
        String string2 = "";
        try {
            string2 = kqo.qF(string);
        }
        catch (Exception exception) {
            throw new iyg("Exception caught.", exception);
        }
        Object object = xStream.fromXML(string2);
        assert (object instanceof SFVendorServiceSkillItem[]);
        SFVendorServiceSkillItem[] sFVendorServiceSkillItemArray = (SFVendorServiceSkillItem[])object;
        aji aji2 = hzz2.ccW().api();
        for (int i2 = 0; i2 < sFVendorServiceSkillItemArray.length; ++i2) {
            SFVendorServiceSkillItem sFVendorServiceSkillItem = sFVendorServiceSkillItemArray[i2];
            hha hha2 = new hha();
            hha2.setGUID(this.fuJ.DT());
            int n2 = hsj.bvK().getType(sFVendorServiceSkillItem.SkillName);
            if (n2 < 0) {
                throw new fwd("SkillName '" + sFVendorServiceSkillItem.SkillName + "' is invalid.");
            }
            hha2.au(n2);
            hha2.cq(1.0f);
            SFTrainingRule sFTrainingRule = lji.Lk(n2);
            if (sFTrainingRule == null) {
                throw new iyg("No trainingrule found for skill '" + hha2.getSkillName() + "'");
            }
            hha2.al(sFTrainingRule.TrainingCost);
            boolean bl2 = hzz2.a(hha2, aji2);
            if (bl2) continue;
            throw new iyg("SkillRepresentation " + hha2.getGUID() + " failed to be added to inventory.");
        }
    }
}

