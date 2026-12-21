// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gdd {
    public aaz k(String string, boolean bl2) {
        Document document = jqv.pK(string);
        jqv.c(document, new hhc(0, 2, 0));
        try {
            Node node = jqv.i("SFClientObject", document);
            aaz aaz2 = this.c(node, bl2);
            return aaz2;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private aaz c(Node node, boolean bl2) {
        Object object;
        Object object2;
        Node node2;
        assert (node != null) : "CONode is null!";
        aaz aaz2 = new aaz();
        if (!bl2) {
            node2 = jqv.i("SFUserName", node);
            object2 = jqv.dJ(node2);
            if (object2 == null || ((String)object2).trim().equals("")) {
                throw new fwd("Node 'SFUserName' has invalid value.");
            }
            node2 = jqv.i("SFPersistentSessionObjectGUID", node);
            object = jqv.dZ(node2);
            if (object == null) {
                throw new fwd("Node 'SFPersistentSessionObjectGUID' has invalid value.");
            }
            if (((SFGUID)object).getObjectGUID() != 50) {
                throw new fwd("PersistentSessionObjectGUID=" + object + " has invalid objectGUID.");
            }
            node2 = jqv.i("SFSessionObjectGUID", node);
            SFGUID sFGUID = jqv.dZ(node2);
            if (sFGUID == null) {
                throw new fwd("Node 'SFSessionObjectGUID' has invalid value.");
            }
            node2 = jqv.i("SFServerOSGUID", node);
            SFGUID sFGUID2 = jqv.dZ(node2);
            if (sFGUID2 == null) {
                throw new fwd("Node 'SFServerOSGUID' has invalid value.");
            }
            node2 = jqv.i("SFClientOSGUID", node);
            SFGUID sFGUID3 = jqv.dZ(node2);
            if (sFGUID3 == null) {
                throw new fwd("Node 'SFClientOSGUID' has invalid value.");
            }
            aaz2.br((String)object2);
            aaz2.aD((SFGUID)object);
            aaz2.aE(sFGUID);
            aaz2.aF(sFGUID2);
            aaz2.aG(sFGUID3);
        }
        if ((object2 = jqv.dS(node2 = jqv.i("SFPosition", node))) == null) {
            throw new fwd("Node 'SFPosition' has invalid value.");
        }
        node2 = jqv.i("SFRotation", node);
        object = jqv.ea(node2);
        if (object == null) {
            throw new fwd("Node 'SFRotation' has invalid value.");
        }
        aaz2.setPosition((SFVector3)object2);
        aaz2.setRotation((jei)object);
        dkh.c(0, "SFClientObjectParser", "parseSFClientObjectNode() Created " + aaz2);
        return aaz2;
    }
}

