// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kkn {
    private lnz kyX = null;

    public List ex(Node node) {
        return this.h(node, false);
    }

    public List h(Node node, boolean bl2) {
        int n2;
        if (node == null) {
            throw new cml("ResourceNode is null.");
        }
        ArrayList arrayList = kvs.cgy();
        List list = jqv.h("SFBooleanAttribute", node);
        int n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            try {
                this.a((Node)list.get(n2), arrayList);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("SFBooleanAttribute", iyg2);
            }
        }
        list = jqv.h("SFEnchantmentAttribute", node);
        n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            try {
                this.b((Node)list.get(n2), arrayList);
                continue;
            }
            catch (iyg iyg3) {
                throw new iyg("SFEnchantmentAttribute", iyg3);
            }
        }
        list = jqv.h("SFFloatAttribute", node);
        n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            try {
                if (bl2) {
                    arrayList.add(this.ey((Node)list.get(n2)));
                    continue;
                }
                this.c((Node)list.get(n2), arrayList);
                continue;
            }
            catch (iyg iyg4) {
                throw new iyg("SFFloatAttribute", iyg4);
            }
        }
        list = jqv.h("SFGUIDAttribute", node);
        n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            try {
                this.d((Node)list.get(n2), arrayList);
                continue;
            }
            catch (iyg iyg5) {
                throw new iyg("SFGUIDAttribute", iyg5);
            }
        }
        list = jqv.h("SFIntegerAttribute", node);
        n3 = list.size();
        for (n2 = 0; n2 < n3; ++n2) {
            try {
                this.e((Node)list.get(n2), arrayList);
                continue;
            }
            catch (iyg iyg6) {
                throw new iyg("SFIntegerAttribute", iyg6);
            }
        }
        Node node2 = jqv.f("SFPositionalInfoAttribute", node);
        if (node2 != null) {
            try {
                this.f(node2, arrayList);
            }
            catch (iyg iyg7) {
                throw new iyg("SFPositionalInfoAttribute", iyg7);
            }
        }
        list = jqv.h("SFStringAttribute", node);
        int n4 = list.size();
        for (n3 = 0; n3 < n4; ++n3) {
            try {
                this.g((Node)list.get(n3), arrayList);
                continue;
            }
            catch (iyg iyg8) {
                throw new iyg("SFStringAttribute", iyg8);
            }
        }
        list = jqv.h("SFVector3Attribute", node);
        n4 = list.size();
        for (n3 = 0; n3 < n4; ++n3) {
            try {
                this.h((Node)list.get(n3), arrayList);
                continue;
            }
            catch (iyg iyg9) {
                throw new iyg("SFVector3Attribute", iyg9);
            }
        }
        return arrayList;
    }

    public dsy[] bf(List list) {
        if (list == null) {
            throw new cml("AttributeNodes list is null.");
        }
        dsy[] dsyArray = new dsy[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                Node node = (Node)list.get(i2);
                String string = jqv.e(node, "Name");
                if (string == null || string.trim().equals("")) {
                    throw new fwd("Node 'Name' has invalid value.");
                }
                int n3 = nc.ai(string);
                if (n3 <= 0) {
                    throw new fwd("AttributeName '" + string + "' is invalid.");
                }
                emx emx2 = nc.bt(n3);
                switch (emx2.eDf) {
                    case 0: {
                        Object object = jqv.e(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new fwd("Node 'Value' has invalid value.");
                        }
                        boolean bl2 = Boolean.parseBoolean((String)object);
                        dsy dsy2 = new exf();
                        dsy2.setType(n3);
                        ((exf)dsy2).hL(bl2);
                        dsyArray[i2] = dsy2;
                        break;
                    }
                    case 1: {
                        if (this.kyX == null) {
                            this.kyX = new lnz(this);
                        }
                        if (n3 == 1440 || n3 == 1456) {
                            dsyArray[i2] = this.a(node, n3);
                            break;
                        }
                        Object object = this.kyX.b(node, n3);
                        dsyArray[i2] = aph.a((s)object);
                        break;
                    }
                    case 2: {
                        Object object = jqv.e(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new fwd("Node 'Value' has invalid value.");
                        }
                        float f2 = Float.parseFloat((String)object);
                        dsy dsy2 = new efr();
                        dsy2.setType(n3);
                        ((efr)dsy2).cL(f2);
                        dsyArray[i2] = dsy2;
                        break;
                    }
                    case 3: {
                        Object object = jqv.e(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new fwd("Node 'Value' has invalid value.");
                        }
                        int n4 = 0;
                        if (n3 == 10384) {
                            n4 = hsj.bvK().getType((String)object);
                            if (n4 <= 0) {
                                throw new fwd("SkillName '" + (String)object + "' is invalid.");
                            }
                        } else {
                            n4 = Integer.parseInt((String)object);
                        }
                        dsy dsy2 = new biu();
                        dsy2.setType(n3);
                        ((biu)dsy2).hT(n4);
                        dsyArray[i2] = dsy2;
                        break;
                    }
                    case 7: {
                        Object object = jqv.e(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new fwd("Node 'Value' has invalid value.");
                        }
                        eme eme2 = new eme();
                        eme2.setType(n3);
                        eme2.ib((String)object);
                        dsyArray[i2] = eme2;
                        break;
                    }
                    default: {
                        throw new iyg("Unhandled datatype provided: " + emx2.eDf);
                    }
                }
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of attribute " + i2 + " failed.", iyg2);
            }
        }
        return dsyArray;
    }

    public int bP(Node node) {
        if (node == null) {
            throw new cml("AttributeName node is null.");
        }
        String string = jqv.dJ(node);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node '" + node.getNodeName() + "' has invalid value.");
        }
        if (nc.aj(string)) {
            return nc.ai(string);
        }
        int n2 = string.indexOf(" ");
        if (n2 < 0) {
            throw new fwd("AttributeName '" + string + "' is invalid.");
        }
        String string2 = string;
        String string3 = string.substring(0, n2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("AttributeName '" + string2 + "' is invalid.");
        }
        if ((string = string.substring(string3.length())) == null || string.trim().equals("")) {
            throw new fwd("AttributeName '" + string2 + "' is invalid.");
        }
        int n3 = nc.ai(string.trim());
        if (n3 <= 0) {
            throw new fwd("AttributeName '" + string2 + "' is invalid.");
        }
        if (string3.equals("Max")) {
            return nc.k(n3, 2);
        }
        throw new fwd("Attribute relation '" + string3 + "' is invalid.");
    }

    public void a(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 0) {
            throw new fwd("BooleanAttribute '" + nc.bg(n2) + "' is not a BooleanAttribute.");
        }
        try {
            node2 = jqv.i("SFValue", node);
            boolean bl2 = jqv.dQ(node2);
            if (nc.bi(n2)) {
                kmt kmt2 = new kmt();
                kmt2.setType(n2);
                kmt2.hL(bl2);
                list.add(kmt2);
            } else {
                exf exf2 = new exf();
                exf2.setType(n2);
                exf2.hL(bl2);
                list.add(exf2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", iyg2);
        }
    }

    public void b(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 1) {
            throw new fwd("EnchantmentAttribute '" + nc.bg(n2) + "' is not an EnchantmentAttribute.");
        }
        if (n2 != 1568) {
            throw new fwd("Defining attribute '" + nc.bg(n2) + "' in a resource is not allowed.");
        }
        try {
            node2 = jqv.i("SFEnchantmentName", node);
            String string = jqv.dJ(node2);
            if (string == null || string.trim().equals("")) {
                throw new iyg("EnchantmentName is invalid.");
            }
            hek hek2 = hsj.mD(string);
            if (hek2 == null) {
                throw new iyg("EnchantmentName '" + string + "' is invalid.");
            }
            node2 = jqv.i("SFEnchantmentStrength", node);
            float f2 = jqv.dL(node2);
            if (f2 > 100.0f) {
                throw new iyg("EnchantmentStrength is too large.");
            }
            if (f2 <= 0.0f) {
                throw new iyg("EnchantmentStrength is too small.");
            }
            if (!(hek2 instanceof SFEnchantmentInfoAddEffect)) {
                String string2 = nc.bg(n2);
                throw new iyg("Attribute '" + string2 + "' should only have Add Effect EnchantmentInfo.");
            }
            bee bee2 = new bee();
            bee2.setType(n2);
            bee2.hg(hek2.Type);
            bee2.cc(f2);
            bee2.j(null);
            hek hek3 = bee2.getEnchantmentInfo();
            if (hek3 != null && hek3 instanceof SFEnchantmentInfoAddEffect) {
                SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect = (SFEnchantmentInfoAddEffect)hek3;
                if (f2 > 2.0f) {
                    throw new iyg("Magnitude is too large.");
                }
            }
            list.add(bee2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", iyg2);
        }
    }

    public efr ey(Node node) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 2) {
            throw new fwd("FloatAttribute '" + nc.bg(n2) + "' is not a FloatAttribute.");
        }
        try {
            node2 = jqv.i("SFValue", node);
            float f2 = jqv.dL(node2);
            efr efr2 = new efr();
            efr2.setType(n2);
            efr2.cL(f2);
            return efr2;
        }
        catch (Exception exception) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", exception);
        }
    }

    public void c(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 2) {
            throw new fwd("FloatAttribute '" + nc.bg(n2) + "' is not a FloatAttribute.");
        }
        try {
            node2 = jqv.i("SFValue", node);
            float f2 = jqv.dL(node2);
            if (nc.bl(n2)) {
                efr efr2 = new bka();
                efr2.setType(n2);
                efr2.cL(f2);
                list.add(efr2);
                node2 = jqv.i("SFMaxMaxValue", node);
                float f3 = jqv.dL(node2);
                efr2 = new efr();
                efr2.setType(nc.k(n2, 4));
                efr2.cL(f3);
                list.add(efr2);
                node2 = jqv.f("SFMaxValue", node);
                float f4 = jqv.dL(node2);
                efr2 = new bka();
                efr2.setType(nc.k(n2, 2));
                efr2.cL(f4);
                list.add(efr2);
                node2 = jqv.f("SFMinValue", node);
                float f5 = jqv.dL(node2);
                efr2 = new efr();
                efr2.setType(nc.k(n2, 1));
                efr2.cL(f5);
                list.add(efr2);
                if (f2 > f4) {
                    throw new fwd("Value > MaxValue for attribute '" + nc.bg(n2) + "'");
                }
                if (f2 < f5) {
                    throw new fwd("Value < MinValue for attribute '" + nc.bg(n2) + "'");
                }
                if (f3 < f4) {
                    throw new fwd("MaxMaxValue < MaxValue for attribute '" + nc.bg(n2) + "'");
                }
            } else {
                efr efr3 = new efr();
                efr3.setType(n2);
                efr3.cL(f2);
                list.add(efr3);
            }
        }
        catch (Exception exception) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", exception);
        }
    }

    public void d(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 4) {
            throw new fwd("SFGUIDAttribute '" + nc.bg(n2) + "' is not a SFGUIDAttribute.");
        }
        try {
            jeh jeh2 = new jeh();
            jeh2.setType(n2);
            node2 = jqv.i("SFValue", node);
            String string = jqv.dJ(node2);
            if (string == null) {
                throw new fwd("TextValue is null.");
            }
            if (string.equalsIgnoreCase("NULL")) {
                jeh2.kF(null);
            } else {
                SFGUID sFGUID = SFGUID.fromString(string.trim());
                if (sFGUID == null) {
                    throw new fwd("AttributeValue is null, but should not be: " + string);
                }
                jeh2.kF(sFGUID);
            }
            list.add(jeh2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", iyg2);
        }
    }

    public void e(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 3) {
            throw new fwd("IntegerAttribute '" + nc.bg(n2) + "' is not an IntegerAttribute.");
        }
        try {
            node2 = jqv.i("SFValue", node);
            int n3 = jqv.dO(node2);
            biu biu2 = new biu();
            biu2.setType(n2);
            biu2.hT(n3);
            list.add(biu2);
        }
        catch (Exception exception) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", exception);
        }
    }

    public void f(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 5) {
            throw new fwd("SFPositionalInfoAttribute '" + nc.bg(n2) + "' is not a SFPositionalInfoAttribute.");
        }
        bkh bkh2 = new bkh();
        bkh2.setType(n2);
        list.add(bkh2);
    }

    public void g(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 7) {
            throw new fwd("StringAttribute '" + nc.bg(n2) + "' is not a StringAttribute.");
        }
        try {
            node2 = jqv.i("SFValue", node);
            String string = jqv.dJ(node2);
            eme eme2 = new eme();
            eme2.setType(n2);
            eme2.ib(string);
            list.add(eme2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", iyg2);
        }
    }

    public void h(Node node, List list) {
        if (node == null) {
            throw new cml("AttributeNode is null.");
        }
        if (list == null) {
            throw new cml("AttributeList is null.");
        }
        Node node2 = jqv.i("SFAttributeName", node);
        int n2 = this.bP(node2);
        if (nc.bf(n2) != 6) {
            throw new fwd("SFVector3Attribute '" + nc.bg(n2) + "' is not a SFVector3Attribute.");
        }
        try {
            avv avv2 = new avv();
            avv2.setType(n2);
            node2 = jqv.i("SFValue", node);
            SFVector3 sFVector3 = jqv.dS(node2);
            if (sFVector3 == null) {
                throw new fwd("AttributeValue is null, but should not be.");
            }
            avv2.M(sFVector3);
            list.add(avv2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of attribute '" + nc.bg(n2) + "' failed.", iyg2);
        }
    }

    private bee a(Node node, int n2) {
        String string = jqv.e(node, "EnchantmentName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'EnchantmentName' has invalid value.");
        }
        hek hek2 = hsj.mD(string);
        if (hek2 == null) {
            throw new fwd("EnchantmentName '" + string + "' is invalid.");
        }
        float f2 = jqv.g(node, "EnchantmentStrength");
        if (f2 > 100.0f) {
            throw new iyg("EnchantmentStrength is too large for attribute '" + nc.bg(n2) + "'");
        }
        if (f2 < -100.0f) {
            throw new iyg("EnchantmentStrength is too small for attribute '" + nc.bg(n2) + "'");
        }
        bee bee2 = new bee();
        bee2.setType(n2);
        bee2.hg(hek2.Type);
        bee2.cc(f2);
        bee2.j(null);
        return bee2;
    }
}

