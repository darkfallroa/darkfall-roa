// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class lxf {
    private lwx bhrq = new lwx();

    public baa ahy(Node node) {
        if (node == null) {
            throw new ach("ModifierNode is null.");
        }
        try {
            Node node2 = lrq.aad("SFModifierClassName", node);
            String string = lrq.aay(node2);
            if (string == null || string.trim().equals("")) {
                throw new aci("ModifierClassName is invalid.");
            }
            if (string.equalsIgnoreCase("SFFloatAttributeModifier")) {
                return this.aaa(node, new azz());
            }
            if (string.equalsIgnoreCase("SFBooleanAttributeModifier")) {
                return this.aaa(node, new azy());
            }
            throw new aco("Invalid ModifierClassName found: " + string);
        }
        catch (acf acf2) {
            throw new acf("Parsing of modifiernode failed.", acf2);
        }
    }

    private azy aaa(Node node, azy azy2) {
        assert (node != null) : "ModifierNode is null!";
        assert (azy2 != null) : "Modifier is null!";
        this.aaa(node, (azx)azy2);
        Node node2 = lrq.aad("SFModifierValue", node);
        boolean bl = lrq.abf(node2);
        azy2.afl(bl);
        return azy2;
    }

    private azz aaa(Node node, azz azz2) {
        assert (node != null) : "ModifierNode is null!";
        assert (azz2 != null) : "Modifier is null!";
        this.aaa(node, (azx)azz2);
        Node node2 = lrq.aad("SFModifierValue", node);
        float f = lrq.aba(node2);
        azz2.ack(f);
        node2 = lrq.aad("SFTickIncrease", node);
        float f2 = lrq.aba(node2);
        azz2.acl(f2);
        return azz2;
    }

    private void aaa(Node node, azx azx2) {
        assert (node != null) : "ModifierNode is null!";
        assert (azx2 != null) : "Modifier is null!";
        this.aab(node, azx2);
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.bhrq.ahl(node2);
        if (n <= 0) {
            throw new aci("AttributeType is invalid.");
        }
        azx2.aot(n);
    }

    private void aab(Node node, azx azx2) {
        assert (node != null) : "ModifierNode is null!";
        assert (azx2 != null) : "Modifier is null!";
        Node node2 = lrq.aaa("SFGUID", node);
        if (node2 != null) {
            SFGUID sFGUID = lrq.abo(node2);
            if (sFGUID == null) {
                throw new aci("Node 'SFGUID' has invalid value.");
            }
            azx2.aiu(sFGUID);
        } else {
            nhv.aav(0, "SFModifierParser", "parseSFModifierNode() Modifier does not have a GUID.");
        }
        node2 = lrq.aad("SFExpirationTime", node);
        double d = lrq.abc(node2);
        if (d <= 0.0 && d != -3.0 && d != -2.0) {
            throw new aci("ExpirationTime is invalid.");
        }
        azx2.abc(d);
        node2 = lrq.aad("SFModifierLayerName", node);
        int n = this.ahz(node2);
        azx2.aou(n);
        node2 = lrq.aad("SFModifierConfigType", node);
        int n2 = this.aia(node2);
        azx2.aov(n2);
        node2 = lrq.aad("SFNumberOfTicks", node);
        int n3 = lrq.abd(node2);
        if (n3 < 0) {
            throw new aci("NumberOfTicks is invalid.");
        }
        azx2.aow(n3);
        Node node3 = lrq.aaa("SFCauseObjectGUID", node);
        if (node3 != null) {
            SFGUID sFGUID = lrq.abo(node3);
            if (sFGUID == null) {
                throw new aci("Node 'SFCauseObjectGUID' has invalid value.");
            }
            azx2.aiv(sFGUID);
            node2 = lrq.aad("SFCauseSkillName", node);
            int n4 = lyt.alm(node2);
            if (n4 <= 0) {
                throw new aci("CauseSkillType is invalid.");
            }
            azx2.aoy(n4);
            node2 = lrq.aad("SFEffectName", node);
            int n5 = this.bhrq.ahl(node2);
            if (n5 <= 0) {
                throw new aci("EffectName is invalid.");
            }
            azx2.aoz(n5);
            node2 = lrq.aad("SFSessionID", node);
            int n6 = lrq.abd(node2);
            if (n6 <= 0) {
                throw new aci("SessionID is invalid.");
            }
            azx2.apa(n6);
        }
    }

    public int ahz(Node node) {
        if (node == null) {
            throw new ach("LayerNode is null.");
        }
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n = bac.afi(string);
        if (n <= 0) {
            throw new aci("ModifierLayerName '" + string + "' is invalid.");
        }
        return n;
    }

    public int aia(Node node) {
        boolean bl;
        if (node == null) {
            throw new ach("ConfigNode is null.");
        }
        int n = 0;
        Node node2 = lrq.aad("SFConvertToPermanentModification", node);
        boolean bl2 = lrq.abf(node2);
        if (bl2) {
            n |= 1;
        }
        if (bl = lrq.abf(node2 = lrq.aad("SFTickToChangeValue", node))) {
            n |= 4;
        }
        return n;
    }
}

