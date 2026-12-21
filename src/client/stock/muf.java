// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.tools.crafting.SFFilterRule;
import spenefett.tools.crafting.SFFilterRule$AttributeConfigTypes;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class muf {
    private final nmk bnhw = new nmk(0, 1, 0);
    private lwx bhrq = new lwx();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private lrs bhqy = new lrs();

    public Map bhp(String string) {
        if (string == null || string.trim().equals("")) {
            throw new acf("FileName is invalid.");
        }
        lqo lqo2 = lqq.bfd(string);
        if (!lqo2.exists()) {
            throw new acf("SFFile '" + String.valueOf(lqo2) + "' was not found.");
        }
        try {
            Object object;
            SFFilterRule sFFilterRule;
            int n;
            int n2;
            Document document = lrq.aan(lqo2);
            lrq.aaa(document, this.bnhw);
            Map map2 = ner.rzk();
            NodeList nodeList = document.getElementsByTagName("SFFilterRuleMulti");
            if (nodeList.getLength() > 0) {
                n2 = nodeList.getLength();
                for (n = 0; n < n2; ++n) {
                    try {
                        sFFilterRule = this.amj(nodeList.item(n));
                        object = ((mue)sFFilterRule).ResourceTypes;
                        for (int i = 0; i < ((int[])object).length; ++i) {
                            Integer n3 = new Integer(object[i]);
                            if (map2.containsKey(n3)) {
                                throw new acf("FilterRule for resource '" + sFFilterRule.duy(object[i]) + "' already exist.");
                            }
                            map2.put(n3, sFFilterRule);
                        }
                        continue;
                    }
                    catch (acf acf2) {
                        throw new acf("Parsing of multi filterrule " + n + " failed.", acf2);
                    }
                }
            }
            if ((nodeList = document.getElementsByTagName("SFFilterRuleSingle")).getLength() > 0) {
                n2 = nodeList.getLength();
                for (n = 0; n < n2; ++n) {
                    try {
                        sFFilterRule = this.amk(nodeList.item(n));
                        object = new Integer(((mug)sFFilterRule).ResourceType);
                        if (map2.containsKey(object)) {
                            throw new acf("FilterRule for resource '" + ((mug)sFFilterRule).rqh() + "' already exist.");
                        }
                        map2.put(object, sFFilterRule);
                        continue;
                    }
                    catch (acf acf3) {
                        throw new acf("Parsing of single filterrule " + n + " failed.", acf3);
                    }
                }
            }
            return map2;
        }
        catch (acf acf4) {
            throw new acf("Parsing of file '" + String.valueOf(lqo2) + "' failed.", acf4);
        }
    }

    private mue amj(Node node) {
        mue mue2 = new mue();
        this.aaa(node, mue2);
        List list = lrq.aac("SFResource", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFResource' nodes found.");
        }
        int[] nArray = new int[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                Node node2 = (Node)list.get(i);
                String string = lrq.aaa(node2, "Name");
                if (string == null || string.trim().equals("")) {
                    throw new acf("Attribute 'Name' has invalid value.");
                }
                nArray[i] = this.ResourceTree.arm(string);
                if (nArray[i] > 0) continue;
                throw new acf("ResourceName '" + string + "' is invalid.");
            }
            catch (acf acf2) {
                throw new acf("Parsing of resourcename " + i + " failed.", acf2);
            }
        }
        mue2.ResourceTypes = nArray;
        return mue2;
    }

    private void aaa(Node node, SFFilterRule sFFilterRule) {
        int n;
        String string;
        Object object;
        Object object2;
        List list = lrq.aac("SFExceptionResource", node);
        int[] nArray = null;
        if (!list.isEmpty()) {
            nArray = new int[list.size()];
            int n2 = list.size();
            for (int i = 0; i < n2; ++i) {
                try {
                    object2 = (Node)list.get(i);
                    object = lrq.aaa((Node)object2, "Name");
                    if (object == null || ((String)object).trim().equals("")) {
                        throw new acf("Attribute 'Name' has invalid value.");
                    }
                    nArray[i] = this.ResourceTree.arm((String)object);
                    if (nArray[i] > 0) continue;
                    throw new acf("ExceptionResourceName '" + (String)object + "' is invalid.");
                }
                catch (acf acf2) {
                    throw new acf("Parsing of exceptionresourcename " + i + " failed.", acf2);
                }
            }
        }
        if ((string = lrq.aaa(node, "AttributeConfigName")) == null || string.trim().equals("")) {
            throw new acf("Attribute 'AttributeConfigName' has invalid value.");
        }
        SFFilterRule$AttributeConfigTypes sFFilterRule$AttributeConfigTypes = SFFilterRule$AttributeConfigTypes.getAttributeConfigType(string);
        if (sFFilterRule$AttributeConfigTypes == null) {
            throw new acf("AttributeConfigName '" + string + "' is invalid.");
        }
        list = lrq.aac("SFRuleForAttribute", node);
        if (list.isEmpty()) {
            throw new acf("No 'SFRuleForAttribute' nodes found.");
        }
        object2 = lrq.aac("SFRuleForEffect", node);
        object = lrq.aac("SFRuleForProtection", node);
        if (object.size() > 1) {
            throw new acf("Too many 'SFRuleForProtection' nodes found: " + object.size());
        }
        muj[] mujArray = new muj[list.size() + object2.size() + object.size()];
        int n3 = list.size();
        int n4 = list.size();
        for (n = 0; n < n4; ++n) {
            try {
                mujArray[n] = this.aml((Node)list.get(n));
                continue;
            }
            catch (acf acf3) {
                throw new acf("Parsing of attribute " + n + " failed.", acf3);
            }
        }
        n4 = object2.size();
        for (n = 0; n < n4; ++n) {
            try {
                mujArray[n3 + n] = this.amm((Node)object2.get(n));
                continue;
            }
            catch (acf acf4) {
                throw new acf("Parsing of effectrule " + n + " failed.", acf4);
            }
        }
        n3 = list.size() + object2.size();
        n4 = object.size();
        for (n = 0; n < n4; ++n) {
            try {
                mujArray[n3 + n] = this.amn((Node)object.get(n));
                continue;
            }
            catch (acf acf5) {
                throw new acf("Parsing of protectionrule " + n + " failed.", acf5);
            }
        }
        sFFilterRule.bnhr = nArray;
        sFFilterRule.bnhs = sFFilterRule$AttributeConfigTypes;
        sFFilterRule.bnht = mujArray;
    }

    private mug amk(Node node) {
        mug mug2 = new mug();
        this.aaa(node, mug2);
        Node node2 = lrq.aad("SFResource", node);
        String string = lrq.aaa(node2, "Name");
        if (string == null || string.trim().equals("")) {
            throw new acf("Attribute 'Name' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new acf("ResourceName '" + string + "' is invalid.");
        }
        mug2.ResourceType = n;
        return mug2;
    }

    private muh aml(Node node) {
        String string = lrq.aaa(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new acf("Attribute 'Name' has invalid value.");
        }
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            throw new acf("AttributeName '" + string + "' is invalid.");
        }
        boolean bl = lrq.aad(node, "SaveAttributeValue");
        muh muh2 = new muh();
        muh2.AttributeType = n;
        muh2.bnhx = bl;
        return muh2;
    }

    private mui amm(Node node) {
        String string = lrq.aaa(node, "Name");
        if (string == null || string.trim().equals("")) {
            throw new acf("Effect 'Name' has invalid value.");
        }
        int n = SFGamelogicInfo.sbv().arm(string);
        if (n <= 0) {
            throw new acf("EffectName '" + string + "' is invalid.");
        }
        boolean bl = lrq.aad(node, "SaveAttributeValue");
        mui mui2 = new mui();
        mui2.EffectType = n;
        mui2.bnhx = bl;
        return mui2;
    }

    private muk amn(Node node) {
        boolean bl = lrq.aad(node, "SaveAttributeValue");
        muk muk2 = new muk();
        muk2.bnhx = bl;
        return muk2;
    }
}

