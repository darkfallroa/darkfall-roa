// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class xb {
    private kkn sh = new kkn();

    public igd t(Node node) {
        if (node == null) {
            throw new cml("ModifierNode is null.");
        }
        try {
            Node node2 = jqv.i("SFModifierClassName", node);
            String string = jqv.dJ(node2);
            if (string == null || string.trim().equals("")) {
                throw new fwd("ModifierClassName is invalid.");
            }
            if (string.equalsIgnoreCase("SFFloatAttributeModifier")) {
                return this.a(node, new dsr());
            }
            if (string.equalsIgnoreCase("SFBooleanAttributeModifier")) {
                return this.a(node, new cfs());
            }
            throw new arb("Invalid ModifierClassName found: " + string);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of modifiernode failed.", iyg2);
        }
    }

    private cfs a(Node node, cfs cfs2) {
        assert (node != null) : "ModifierNode is null!";
        assert (cfs2 != null) : "Modifier is null!";
        this.a(node, (bxz)cfs2);
        Node node2 = jqv.i("SFModifierValue", node);
        boolean bl2 = jqv.dQ(node2);
        cfs2.es(bl2);
        return cfs2;
    }

    private dsr a(Node node, dsr dsr2) {
        assert (node != null) : "ModifierNode is null!";
        assert (dsr2 != null) : "Modifier is null!";
        this.a(node, (bxz)dsr2);
        Node node2 = jqv.i("SFModifierValue", node);
        float f2 = jqv.dL(node2);
        dsr2.fd(f2);
        node2 = jqv.i("SFTickIncrease", node);
        float f3 = jqv.dL(node2);
        dsr2.fe(f3);
        return dsr2;
    }

    private void a(Node node, bxz bxz2) {
        assert (node != null) : "ModifierNode is null!";
        assert (bxz2 != null) : "Modifier is null!";
        this.b(node, bxz2);
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.sh.bP(node2);
        if (n2 <= 0) {
            throw new fwd("AttributeType is invalid.");
        }
        bxz2.fU(n2);
    }

    private void b(Node node, bxz bxz2) {
        assert (node != null) : "ModifierNode is null!";
        assert (bxz2 != null) : "Modifier is null!";
        Node node2 = jqv.f("SFGUID", node);
        if (node2 != null) {
            SFGUID sFGUID = jqv.dZ(node2);
            if (sFGUID == null) {
                throw new fwd("Node 'SFGUID' has invalid value.");
            }
            bxz2.setGUID(sFGUID);
        } else {
            dkh.c(0, "SFModifierParser", "parseSFModifierNode() Modifier does not have a GUID.");
        }
        node2 = jqv.i("SFExpirationTime", node);
        double d2 = jqv.dN(node2);
        if (d2 <= 0.0 && d2 != -3.0 && d2 != -2.0) {
            throw new fwd("ExpirationTime is invalid.");
        }
        bxz2.bm(d2);
        node2 = jqv.i("SFModifierLayerName", node);
        int n2 = this.u(node2);
        bxz2.Cb(n2);
        node2 = jqv.i("SFModifierConfigType", node);
        int n3 = this.v(node2);
        bxz2.kF(n3);
        node2 = jqv.i("SFNumberOfTicks", node);
        int n4 = jqv.dO(node2);
        if (n4 < 0) {
            throw new fwd("NumberOfTicks is invalid.");
        }
        bxz2.Cc(n4);
        Node node3 = jqv.f("SFCauseObjectGUID", node);
        if (node3 != null) {
            SFGUID sFGUID = jqv.dZ(node3);
            if (sFGUID == null) {
                throw new fwd("Node 'SFCauseObjectGUID' has invalid value.");
            }
            bxz2.jU(sFGUID);
            node2 = jqv.i("SFCauseSkillName", node);
            int n5 = gwn.bJ(node2);
            if (n5 <= 0) {
                throw new fwd("CauseSkillType is invalid.");
            }
            bxz2.Ce(n5);
            node2 = jqv.i("SFEffectName", node);
            int n6 = this.sh.bP(node2);
            if (n6 <= 0) {
                throw new fwd("EffectName is invalid.");
            }
            bxz2.ab(n6);
            node2 = jqv.i("SFSessionID", node);
            int n7 = jqv.dO(node2);
            if (n7 <= 0) {
                throw new fwd("SessionID is invalid.");
            }
            bxz2.lR(n7);
        }
    }

    public int u(Node node) {
        if (node == null) {
            throw new cml("LayerNode is null.");
        }
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        int n2 = iwi.oB(string);
        if (n2 <= 0) {
            throw new fwd("ModifierLayerName '" + string + "' is invalid.");
        }
        return n2;
    }

    public int v(Node node) {
        boolean bl2;
        if (node == null) {
            throw new cml("ConfigNode is null.");
        }
        int n2 = 0;
        Node node2 = jqv.i("SFConvertToPermanentModification", node);
        boolean bl3 = jqv.dQ(node2);
        if (bl3) {
            n2 |= 1;
        }
        if (bl2 = jqv.dQ(node2 = jqv.i("SFTickToChangeValue", node))) {
            n2 |= 4;
        }
        return n2;
    }
}

