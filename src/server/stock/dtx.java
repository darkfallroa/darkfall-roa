// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.tools.crafting.SFFilterRule$AttributeConfigTypes;

public class dtx {
    private final hhc ly = new hhc(0, 1, 0);
    private kkn sh = new kkn();
    private dux ResourceTree = hsj.bvJ();
    private cuj bB = new cuj();

    public Map fF(String string) {
        if (string == null || string.trim().equals("")) {
            throw new iyg("FileName is invalid.");
        }
        jtz jtz2 = kqo.qL(string);
        if (!jtz2.exists()) {
            throw new iyg("SFFile '" + jtz2 + "' was not found.");
        }
        try {
            Object object;
            lqh lqh2;
            int n2;
            int n3;
            Document document = jqv.al(jtz2);
            jqv.c(document, this.ly);
            Map map2 = kvs.cgz();
            NodeList nodeList = document.getElementsByTagName("SFFilterRuleMulti");
            if (nodeList.getLength() > 0) {
                n3 = nodeList.getLength();
                for (n2 = 0; n2 < n3; ++n2) {
                    try {
                        lqh2 = this.ba(nodeList.item(n2));
                        object = ((ezu)lqh2).ResourceTypes;
                        for (int i2 = 0; i2 < ((int[])object).length; ++i2) {
                            Integer n4 = new Integer(object[i2]);
                            if (map2.containsKey(n4)) {
                                throw new iyg("FilterRule for resource '" + lqh2.io(object[i2]) + "' already exist.");
                            }
                            map2.put(n4, lqh2);
                        }
                        continue;
                    }
                    catch (iyg iyg2) {
                        throw new iyg("Parsing of multi filterrule " + n2 + " failed.", iyg2);
                    }
                }
            }
            if ((nodeList = document.getElementsByTagName("SFFilterRuleSingle")).getLength() > 0) {
                n3 = nodeList.getLength();
                for (n2 = 0; n2 < n3; ++n2) {
                    try {
                        lqh2 = this.bb(nodeList.item(n2));
                        object = new Integer(((dk)lqh2).ResourceType);
                        if (map2.containsKey(object)) {
                            throw new iyg("FilterRule for resource '" + ((dk)lqh2).getResourceName() + "' already exist.");
                        }
                        map2.put(object, lqh2);
                        continue;
                    }
                    catch (iyg iyg3) {
                        throw new iyg("Parsing of single filterrule " + n2 + " failed.", iyg3);
                    }
                }
            }
            return map2;
        }
        catch (iyg iyg4) {
            throw new iyg("Parsing of file '" + jtz2 + "' failed.", iyg4);
        }
    }

    private ezu ba(Node node) {
        ezu ezu2 = new ezu();
        this.a(node, ezu2);
        List list = jqv.h("SFResource", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFResource' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                Node node2 = (Node)list.get(i2);
                String string = jqv.e(node2, "Name");
                if (string == null || string.trim().equals("")) {
                    throw new iyg("Attribute 'Name' has invalid value.");
                }
                nArray[i2] = this.ResourceTree.getType(string);
                if (nArray[i2] > 0) continue;
                throw new iyg("ResourceName '" + string + "' is invalid.");
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of resourcename " + i2 + " failed.", iyg2);
            }
        }
        ezu2.ResourceTypes = nArray;
        return ezu2;
    }

    private void a(Node node, lqh lqh2) {
        int n2;
        String string;
        Object object;
        Object object2;
        List list = jqv.h("SFExceptionResource", node);
        int[] nArray = null;
        if (!list.isEmpty()) {
            nArray = new int[list.size()];
            int n3 = list.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                try {
                    object2 = (Node)list.get(i2);
                    object = jqv.e((Node)object2, "Name");
                    if (object == null || ((String)object).trim().equals("")) {
                        throw new iyg("Attribute 'Name' has invalid value.");
                    }
                    nArray[i2] = this.ResourceTree.getType((String)object);
                    if (nArray[i2] > 0) continue;
                    throw new iyg("ExceptionResourceName '" + (String)object + "' is invalid.");
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of exceptionresourcename " + i2 + " failed.", iyg2);
                }
            }
        }
        if ((string = jqv.e(node, "AttributeConfigName")) == null || string.trim().equals("")) {
            throw new iyg("Attribute 'AttributeConfigName' has invalid value.");
        }
        SFFilterRule$AttributeConfigTypes sFFilterRule$AttributeConfigTypes = SFFilterRule$AttributeConfigTypes.getAttributeConfigType(string);
        if (sFFilterRule$AttributeConfigTypes == null) {
            throw new iyg("AttributeConfigName '" + string + "' is invalid.");
        }
        list = jqv.h("SFRuleForAttribute", node);
        if (list.isEmpty()) {
            throw new iyg("No 'SFRuleForAttribute' nodes found.");
        }
        object2 = jqv.h("SFRuleForEffect", node);
        object = jqv.h("SFRuleForProtection", node);
        if (object.size() > 1) {
            throw new iyg("Too many 'SFRuleForProtection' nodes found: " + object.size());
        }
        fua[] fuaArray = new fua[list.size() + object2.size() + object.size()];
        int n4 = list.size();
        int n5 = list.size();
        for (n2 = 0; n2 < n5; ++n2) {
            try {
                fuaArray[n2] = this.bc((Node)list.get(n2));
                continue;
            }
            catch (iyg iyg3) {
                throw new iyg("Parsing of attribute " + n2 + " failed.", iyg3);
            }
        }
        n5 = object2.size();
        for (n2 = 0; n2 < n5; ++n2) {
            try {
                fuaArray[n4 + n2] = this.bd((Node)object2.get(n2));
                continue;
            }
            catch (iyg iyg4) {
                throw new iyg("Parsing of effectrule " + n2 + " failed.", iyg4);
            }
        }
        n4 = list.size() + object2.size();
        n5 = object.size();
        for (n2 = 0; n2 < n5; ++n2) {
            try {
                fuaArray[n4 + n2] = this.be((Node)object.get(n2));
                continue;
            }
            catch (iyg iyg5) {
                throw new iyg("Parsing of protectionrule " + n2 + " failed.", iyg5);
            }
        }
        lqh2.lqY = nArray;
        lqh2.lqZ = sFFilterRule$AttributeConfigTypes;
        lqh2.lra = fuaArray;
    }

    private dk bb(Node node) {
        dk dk2 = new dk();
        this.a(node, dk2);
        Node node2 = jqv.i("SFResource", node);
        String string = jqv.e(node2, "Name");
        if (string == null || string.trim().equals("")) {
            throw new iyg("Attribute 'Name' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new iyg("ResourceName '" + string + "' is invalid.");
        }
        dk2.ResourceType = n2;
        return dk2;
    }

    private cbu bc(Node node) {
        String string = jqv.e(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new iyg("Attribute 'Name' has invalid value.");
        }
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            throw new iyg("AttributeName '" + string + "' is invalid.");
        }
        boolean bl2 = jqv.h(node, "SaveAttributeValue");
        cbu cbu2 = new cbu();
        cbu2.AttributeType = n2;
        cbu2.gUk = bl2;
        return cbu2;
    }

    private hli bd(Node node) {
        String string = jqv.e(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new iyg("Effect 'Name' has invalid value.");
        }
        int n2 = hsj.bvG().getType(string);
        if (n2 <= 0) {
            throw new iyg("EffectName '" + string + "' is invalid.");
        }
        boolean bl2 = jqv.h(node, "SaveAttributeValue");
        hli hli2 = new hli();
        hli2.EffectType = n2;
        hli2.gUk = bl2;
        return hli2;
    }

    private cky be(Node node) {
        boolean bl2 = jqv.h(node, "SaveAttributeValue");
        cky cky2 = new cky();
        cky2.gUk = bl2;
        return cky2;
    }
}

