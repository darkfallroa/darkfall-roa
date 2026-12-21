// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lrx {
    public ahb aat(String string, boolean bl) {
        Document document = lrq.bfw(string);
        lrq.aaa(document, new nmk(0, 2, 0));
        try {
            Node node = lrq.aad("SFClientObject", document);
            ahb ahb2 = this.aaa(node, bl);
            return ahb2;
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private ahb aaa(Node node, boolean bl) {
        Object object;
        Object object2;
        Node node2;
        assert (node != null) : "CONode is null!";
        ahb ahb2 = new ahb();
        if (!bl) {
            node2 = lrq.aad("SFUserName", node);
            object2 = lrq.aay(node2);
            if (object2 == null || ((String)object2).trim().equals("")) {
                throw new aci("Node 'SFUserName' has invalid value.");
            }
            node2 = lrq.aad("SFPersistentSessionObjectGUID", node);
            object = lrq.abo(node2);
            if (object == null) {
                throw new aci("Node 'SFPersistentSessionObjectGUID' has invalid value.");
            }
            if (((SFGUID)object).getObjectGUID() != 50) {
                throw new aci("PersistentSessionObjectGUID=" + String.valueOf(object) + " has invalid objectGUID.");
            }
            node2 = lrq.aad("SFSessionObjectGUID", node);
            SFGUID sFGUID = lrq.abo(node2);
            if (sFGUID == null) {
                throw new aci("Node 'SFSessionObjectGUID' has invalid value.");
            }
            node2 = lrq.aad("SFServerOSGUID", node);
            SFGUID sFGUID2 = lrq.abo(node2);
            if (sFGUID2 == null) {
                throw new aci("Node 'SFServerOSGUID' has invalid value.");
            }
            node2 = lrq.aad("SFClientOSGUID", node);
            SFGUID sFGUID3 = lrq.abo(node2);
            if (sFGUID3 == null) {
                throw new aci("Node 'SFClientOSGUID' has invalid value.");
            }
            ahb2.acp((String)object2);
            ahb2.act((SFGUID)object);
            ahb2.acu(sFGUID);
            ahb2.acv(sFGUID2);
            ahb2.acw(sFGUID3);
        }
        if ((object2 = lrq.abh(node2 = lrq.aad("SFPosition", node))) == null) {
            throw new aci("Node 'SFPosition' has invalid value.");
        }
        node2 = lrq.aad("SFRotation", node);
        object = lrq.abp(node2);
        if (object == null) {
            throw new aci("Node 'SFRotation' has invalid value.");
        }
        ahb2.setPosition((SFVector3)object2);
        ahb2.setRotation((nir)object);
        nhv.aav(0, "SFClientObjectParser", "parseSFClientObjectNode() Created " + String.valueOf(ahb2));
        return ahb2;
    }
}

