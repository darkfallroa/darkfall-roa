// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoArmorEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoProcEffect;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class lwx {
    private lxe bijh = null;

    public List ahk(Node node) {
        return this.aae(node, false);
    }

    public List aae(Node node, boolean bl) {
        if (node == null) {
            throw new ach("ResourceNode is null.");
        }
        ArrayList arrayList = ner.rzj();
        List list = lrq.aac("SFBooleanAttribute", node);
        for (Iterator iterator : list) {
            try {
                this.aab((Node)((Object)iterator), arrayList);
            }
            catch (acf acf2) {
                throw new acf("SFBooleanAttribute", acf2);
            }
        }
        list = lrq.aac("SFEnchantmentAttribute", node);
        for (Iterator iterator : list) {
            try {
                this.aac((Node)((Object)iterator), arrayList);
            }
            catch (acf acf3) {
                throw new acf("SFEnchantmentAttribute", acf3);
            }
        }
        list = lrq.aac("SFFloatAttribute", node);
        for (Iterator iterator : list) {
            try {
                if (bl) {
                    arrayList.add(this.ahm((Node)((Object)iterator)));
                    continue;
                }
                this.aad((Node)((Object)iterator), arrayList);
            }
            catch (acf acf4) {
                throw new acf("SFFloatAttribute", acf4);
            }
        }
        list = lrq.aac("SFGUIDAttribute", node);
        for (Iterator iterator : list) {
            try {
                this.aae((Node)((Object)iterator), arrayList);
            }
            catch (acf acf5) {
                throw new acf("SFGUIDAttribute", acf5);
            }
        }
        list = lrq.aac("SFIntegerAttribute", node);
        for (Iterator iterator : list) {
            try {
                this.aaf((Node)((Object)iterator), arrayList);
            }
            catch (acf acf6) {
                throw new acf("SFIntegerAttribute", acf6);
            }
        }
        Node node2 = lrq.aaa("SFPositionalInfoAttribute", node);
        if (node2 != null) {
            try {
                this.aag(node2, arrayList);
            }
            catch (acf acf7) {
                throw new acf("SFPositionalInfoAttribute", acf7);
            }
        }
        list = lrq.aac("SFStringAttribute", node);
        for (Node node3 : list) {
            try {
                this.aai(node3, arrayList);
            }
            catch (acf acf8) {
                throw new acf("SFStringAttribute", acf8);
            }
        }
        list = lrq.aac("SFRuneBookPositions", node);
        for (Node node3 : list) {
            try {
                this.aah(node3, arrayList);
            }
            catch (acf acf9) {
                throw new acf("SFRuneBookPositions", acf9);
            }
        }
        list = lrq.aac("SFVector3Attribute", node);
        for (Node node3 : list) {
            try {
                this.aaj(node3, arrayList);
            }
            catch (acf acf10) {
                throw new acf("SFVector3Attribute", acf10);
            }
        }
        return arrayList;
    }

    public afm[] afb(List list) {
        if (list == null) {
            throw new ach("AttributeNodes list is null.");
        }
        afm[] afmArray = new afm[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                Node node = (Node)list.get(i);
                String string = lrq.aaa(node, "Name");
                if (string == null || string.trim().equals("")) {
                    throw new aci("Node 'Name' has invalid value.");
                }
                int n2 = SFAttributeTypes.ace(string);
                if (n2 <= 0) {
                    throw new aci("AttributeName '" + string + "' is invalid.");
                }
                afr afr2 = SFAttributeTypes.aen(n2);
                switch (afr2.cbh) {
                    case 0: {
                        Object object = lrq.aaa(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new aci("Node 'Value' has invalid value.");
                        }
                        boolean bl = Boolean.parseBoolean((String)object);
                        afm afm2 = new afs();
                        afm2.setType(n2);
                        ((afs)afm2).acc(bl);
                        afmArray[i] = afm2;
                        break;
                    }
                    case 1: {
                        if (this.bijh == null) {
                            this.bijh = new lxe(this);
                        }
                        if (n2 == 1440 || n2 == 1456) {
                            afmArray[i] = this.aab(node, n2);
                            break;
                        }
                        Object object = this.bijh.aac(node, n2);
                        afmArray[i] = dds.aaa((ddq)object);
                        break;
                    }
                    case 2: {
                        Object object = lrq.aaa(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new aci("Node 'Value' has invalid value.");
                        }
                        float f = Float.parseFloat((String)object);
                        afm afm2 = new afu();
                        afm2.setType(n2);
                        ((afu)afm2).aak(f);
                        afmArray[i] = afm2;
                        break;
                    }
                    case 3: {
                        Object object = lrq.aaa(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new aci("Node 'Value' has invalid value.");
                        }
                        int n3 = 0;
                        if (n2 == 10384) {
                            n3 = SFGamelogicInfo.sbz().arm((String)object);
                            if (n3 <= 0) {
                                throw new aci("SkillName '" + (String)object + "' is invalid.");
                            }
                        } else {
                            n3 = Integer.parseInt((String)object);
                        }
                        afm afm2 = new afx();
                        afm2.setType(n2);
                        ((afx)afm2).aet(n3);
                        afmArray[i] = afm2;
                        break;
                    }
                    case 7: {
                        Object object = lrq.aaa(node, "Value");
                        if (object == null || ((String)object).trim().equals("")) {
                            throw new aci("Node 'Value' has invalid value.");
                        }
                        agi agi2 = new agi();
                        agi2.setType(n2);
                        agi2.ach((String)object);
                        afmArray[i] = agi2;
                        break;
                    }
                    default: {
                        throw new acf("Unhandled datatype provided: " + afr2.cbh);
                    }
                }
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of attribute " + i + " failed.", acf2);
            }
        }
        return afmArray;
    }

    public int ahl(Node node) {
        if (node == null) {
            throw new ach("AttributeName node is null.");
        }
        String string = lrq.aay(node);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node '" + node.getNodeName() + "' has invalid value.");
        }
        if (SFAttributeTypes.acf(string)) {
            return SFAttributeTypes.ace(string);
        }
        int n = string.indexOf(" ");
        if (n < 0) {
            throw new aci("AttributeName '" + string + "' is invalid.");
        }
        String string2 = string;
        String string3 = string.substring(0, n);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("AttributeName '" + string2 + "' is invalid.");
        }
        if ((string = string.substring(string3.length())) == null || string.trim().equals("")) {
            throw new aci("AttributeName '" + string2 + "' is invalid.");
        }
        int n2 = SFAttributeTypes.ace(string.trim());
        if (n2 <= 0) {
            throw new aci("AttributeName '" + string2 + "' is invalid.");
        }
        if (string3.equals("Max")) {
            return SFAttributeTypes.aan(n2, 2);
        }
        throw new aci("Attribute relation '" + string3 + "' is invalid.");
    }

    public void aab(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 0) {
            throw new aci("BooleanAttribute '" + SFAttributeTypes.adx(n) + "' is not a BooleanAttribute.");
        }
        try {
            node2 = lrq.aad("SFValue", node);
            boolean bl = lrq.abf(node2);
            if (SFAttributeTypes.adz(n)) {
                afz afz2 = new afz();
                afz2.setType(n);
                afz2.acc(bl);
                list.add(afz2);
            } else {
                afs afs2 = new afs();
                afs2.setType(n);
                afs2.acc(bl);
                list.add(afs2);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", acf2);
        }
    }

    public void aac(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 1) {
            throw new aci("EnchantmentAttribute '" + SFAttributeTypes.adx(n) + "' is not an EnchantmentAttribute.");
        }
        switch (n) {
            case 1450: 
            case 1451: 
            case 1467: 
            case 1468: 
            case 1482: 
            case 1483: 
            case 1568: 
            case 1584: 
            case 1600: 
            case 1616: {
                break;
            }
            default: {
                throw new aci("Defining attribute '" + SFAttributeTypes.adx(n) + "' in a resource is not allowed.");
            }
        }
        try {
            switch (n) {
                case 1450: 
                case 1451: 
                case 1467: 
                case 1468: {
                    node2 = lrq.aad("SFEnchantmentName", node);
                    String string = lrq.aay(node2);
                    if (string == null || string.trim().equals("")) {
                        throw new acf("EnchantmentName is invalid.");
                    }
                    azm azm2 = SFGamelogicInfo.brc(string);
                    if (azm2 == null) {
                        throw new acf("EnchantmentName '" + string + "' is invalid.");
                    }
                    node2 = lrq.aad("SFEnchantmentStrength", node);
                    float f = lrq.aba(node2);
                    if (f > 100.0f) {
                        throw new acf("EnchantmentStrength is too large.");
                    }
                    if (f <= 0.0f) {
                        throw new acf("EnchantmentStrength is too small.");
                    }
                    if (!(azm2 instanceof SFEnchantmentInfoArmorEffect)) {
                        String string2 = SFAttributeTypes.adx(n);
                        throw new acf("Attribute '" + string2 + "' should only have Armor Effect EnchantmentInfo.");
                    }
                    aft aft2 = new aft();
                    aft2.setType(n);
                    aft2.aeo(azm2.Type);
                    aft2.aai(f);
                    aft2.aaa((int[])null);
                    aft2.aep(((SFEnchantmentInfoArmorEffect)azm2).SkillType);
                    aft2.aaa((int[])null);
                    azm azm3 = aft2.getEnchantmentInfo();
                    if (azm3 != null && azm3 instanceof SFEnchantmentInfoArmorEffect) {
                        SFEnchantmentInfoArmorEffect sFEnchantmentInfoArmorEffect = (SFEnchantmentInfoArmorEffect)azm3;
                        if (f > 2.0f) {
                            throw new acf("Magnitude is too large.");
                        }
                    }
                    list.add(aft2);
                    break;
                }
                case 1482: {
                    String string;
                    node2 = lrq.aad("SFSkillName", node);
                    String string3 = lrq.aay(node2);
                    if (string3 == null || string3.trim().equals("")) {
                        throw new acf("EnchantmentName is invalid.");
                    }
                    int n2 = SFGamelogicInfo.sbz().arm(string3);
                    if (n2 <= 0) {
                        throw new acf("skillType is invalid");
                    }
                    node2 = lrq.aad("SFSkillLevel", node);
                    int n3 = lrq.abd(node2);
                    if (n3 < 1 || n3 > 5) {
                        throw new acf("skillLevel is out of bounds (1-5)");
                    }
                    node2 = lrq.aad("SFProcessProbability", node);
                    float f = lrq.aba(node2);
                    if (f <= 0.0f) {
                        throw new acf("Probability too low");
                    }
                    if (f > 1.0f) {
                        f = 1.0f;
                    }
                    if ((string = lrq.aay(node2 = lrq.aad("SFEnchantmentName", node))) == null || string.trim().equals("")) {
                        throw new acf("EnchantmentName is invalid.");
                    }
                    azm azm4 = SFGamelogicInfo.brc(string);
                    if (azm4 == null) {
                        throw new acf("EnchantmentName '" + string + "' is invalid.");
                    }
                    if (!(azm4 instanceof SFEnchantmentInfoProcEffect)) {
                        String string4 = SFAttributeTypes.adx(n);
                        throw new acf("Attribute '" + string4 + "' should only have Add Effect EnchantmentInfo.");
                    }
                    aft aft3 = new aft();
                    aft3.setType(n);
                    aft3.aeo(azm4.Type);
                    aft3.aai(1.0f);
                    aft3.aaa((int[])null);
                    aft3.aep(n2);
                    aft3.aeq(n3);
                    aft3.aah(f);
                    list.add(aft3);
                    break;
                }
                case 1568: {
                    node2 = lrq.aad("SFEnchantmentName", node);
                    String string = lrq.aay(node2);
                    if (string == null || string.trim().equals("")) {
                        throw new acf("EnchantmentName is invalid.");
                    }
                    azm azm5 = SFGamelogicInfo.brc(string);
                    if (azm5 == null) {
                        throw new acf("EnchantmentName '" + string + "' is invalid.");
                    }
                    node2 = lrq.aad("SFEnchantmentStrength", node);
                    float f = lrq.aba(node2);
                    if (f > 100.0f) {
                        throw new acf("EnchantmentStrength is too large.");
                    }
                    if (f <= 0.0f) {
                        throw new acf("EnchantmentStrength is too small.");
                    }
                    if (!(azm5 instanceof SFEnchantmentInfoAddEffect)) {
                        String string5 = SFAttributeTypes.adx(n);
                        throw new acf("Attribute '" + string5 + "' should only have Add Effect EnchantmentInfo.");
                    }
                    aft aft4 = new aft();
                    aft4.setType(n);
                    aft4.aeo(azm5.Type);
                    aft4.aai(f);
                    aft4.aaa((int[])null);
                    azm azm6 = aft4.getEnchantmentInfo();
                    if (azm6 != null && azm6 instanceof SFEnchantmentInfoAddEffect) {
                        SFEnchantmentInfoAddEffect sFEnchantmentInfoAddEffect = (SFEnchantmentInfoAddEffect)azm6;
                        if (f > 2.0f) {
                            throw new acf("Magnitude is too large.");
                        }
                    }
                    list.add(aft4);
                    break;
                }
                case 1584: 
                case 1600: 
                case 1616: {
                    Object object;
                    node2 = lrq.aad("SFEnchantmentName", node);
                    String string = lrq.aay(node2);
                    if (string == null) {
                        throw new acf("EnchantmentName is invalid.");
                    }
                    if (string.trim().equals("NULL")) {
                        object = new aft();
                        ((afm)object).setType(n);
                        ((aft)object).aeo(-1);
                        ((aft)object).aai(0.0f);
                        ((aft)object).aaa((int[])null);
                        list.add(object);
                    }
                    if ((object = SFGamelogicInfo.brc(string)) == null) {
                        throw new acf("EnchantmentName '" + string + "' is invalid.");
                    }
                    node2 = lrq.aad("SFEnchantmentStrength", node);
                    float f = lrq.aba(node2);
                    if (f > 100.0f) {
                        throw new acf("EnchantmentStrength is too large.");
                    }
                    if (f <= 0.0f) {
                        throw new acf("EnchantmentStrength is too small.");
                    }
                    aft aft5 = new aft();
                    aft5.setType(n);
                    aft5.aeo(((azm)object).Type);
                    aft5.aai(f);
                    aft5.aaa((int[])null);
                    list.add(aft5);
                    break;
                }
                case 1483: {
                    node2 = lrq.aad("SFEnchantmentName", node);
                    String string = lrq.aay(node2);
                    if (string == null || string.trim().equals("")) {
                        throw new acf("EnchantmentName is invalid.");
                    }
                    azm azm7 = SFGamelogicInfo.brc(string);
                    if (azm7 == null) {
                        throw new acf("EnchantmentName '" + string + "' is invalid.");
                    }
                    node2 = lrq.aad("SFEnchantmentStrength", node);
                    float f = lrq.aba(node2);
                    if (f > 100.0f) {
                        throw new acf("EnchantmentStrength is too large.");
                    }
                    if (f <= 0.0f) {
                        throw new acf("EnchantmentStrength is too small.");
                    }
                    aft aft6 = new aft();
                    aft6.setType(n);
                    aft6.aeo(azm7.Type);
                    aft6.aai(f);
                    aft6.aaa((int[])null);
                    list.add(aft6);
                    break;
                }
                default: {
                    throw new acf("AttributeType WTF?");
                }
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", acf2);
        }
    }

    public afu ahm(Node node) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 2) {
            throw new aci("FloatAttribute '" + SFAttributeTypes.adx(n) + "' is not a FloatAttribute.");
        }
        try {
            node2 = lrq.aad("SFValue", node);
            float f = lrq.aba(node2);
            afu afu2 = new afu();
            afu2.setType(n);
            afu2.aak(f);
            return afu2;
        }
        catch (Exception exception) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", exception);
        }
    }

    public void aad(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 2) {
            throw new aci("FloatAttribute '" + SFAttributeTypes.adx(n) + "' is not a FloatAttribute.");
        }
        try {
            node2 = lrq.aad("SFValue", node);
            float f = lrq.aba(node2);
            if (SFAttributeTypes.aec(n)) {
                afu afu2 = new aga();
                afu2.setType(n);
                afu2.aak(f);
                list.add(afu2);
                node2 = lrq.aaa("SFMaxMaxValue", node);
                float f2 = f;
                if (node2 != null) {
                    f2 = lrq.aba(node2);
                }
                afu2 = new afu();
                afu2.setType(SFAttributeTypes.aan(n, 4));
                afu2.aak(f2);
                list.add(afu2);
                node2 = lrq.aaa("SFMaxValue", node);
                float f3 = f;
                if (node2 != null) {
                    f3 = lrq.aba(node2);
                }
                afu2 = new aga();
                afu2.setType(SFAttributeTypes.aan(n, 2));
                afu2.aak(f3);
                list.add(afu2);
                node2 = lrq.aaa("SFMinValue", node);
                float f4 = f;
                if (node2 != null) {
                    f4 = lrq.aba(node2);
                }
                afu2 = new afu();
                afu2.setType(SFAttributeTypes.aan(n, 1));
                afu2.aak(f4);
                list.add(afu2);
                if (f > f3) {
                    throw new aci("Value > MaxValue for attribute '" + SFAttributeTypes.adx(n) + "'");
                }
                if (f < f4) {
                    throw new aci("Value < MinValue for attribute '" + SFAttributeTypes.adx(n) + "'");
                }
                if (f2 < f3) {
                    throw new aci("MaxMaxValue < MaxValue for attribute '" + SFAttributeTypes.adx(n) + "'");
                }
            } else {
                afu afu3 = new afu();
                afu3.setType(n);
                afu3.aak(f);
                list.add(afu3);
            }
        }
        catch (Exception exception) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", exception);
        }
    }

    public void aae(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 4) {
            throw new aci("SFGUIDAttribute '" + SFAttributeTypes.adx(n) + "' is not a SFGUIDAttribute.");
        }
        try {
            afw afw2 = new afw();
            afw2.setType(n);
            node2 = lrq.aad("SFValue", node);
            String string = lrq.aay(node2);
            if (string == null) {
                throw new aci("TextValue is null.");
            }
            if (string.equalsIgnoreCase("NULL")) {
                afw2.abk(null);
            } else {
                SFGUID sFGUID = SFGUID.fromString(string.trim());
                if (sFGUID == null) {
                    throw new aci("AttributeValue is null, but should not be: " + string);
                }
                afw2.abk(sFGUID);
            }
            list.add(afw2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", acf2);
        }
    }

    public void aaf(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 3) {
            throw new aci("IntegerAttribute '" + SFAttributeTypes.adx(n) + "' is not an IntegerAttribute.");
        }
        try {
            node2 = lrq.aad("SFValue", node);
            int n2 = lrq.abd(node2);
            afx afx2 = new afx();
            afx2.setType(n);
            afx2.aet(n2);
            list.add(afx2);
        }
        catch (Exception exception) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", exception);
        }
    }

    public void aag(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 5) {
            throw new aci("SFPositionalInfoAttribute '" + SFAttributeTypes.adx(n) + "' is not a SFPositionalInfoAttribute.");
        }
        agg agg2 = new agg();
        agg2.setType(n);
        list.add(agg2);
    }

    public void aah(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 8) {
            throw new aci("RuneBookAttribute '" + SFAttributeTypes.adx(n) + "' is not a StringAttribute.");
        }
        try {
            node2 = lrq.aad("SlotCount", node);
            int n2 = lrq.abd(node2);
            SFRuneBookPositions sFRuneBookPositions = new SFRuneBookPositions(n2);
            sFRuneBookPositions.setType(n);
            list.add(sFRuneBookPositions);
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException("RuneBookAttribute '" + SFAttributeTypes.adx(n) + "' malformed slot count.");
        }
    }

    public void aai(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 7) {
            throw new aci("StringAttribute '" + SFAttributeTypes.adx(n) + "' is not a StringAttribute.");
        }
        try {
            node2 = lrq.aad("SFValue", node);
            String string = lrq.aay(node2);
            agi agi2 = new agi();
            agi2.setType(n);
            agi2.ach(string);
            list.add(agi2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", acf2);
        }
    }

    public void aaj(Node node, List list) {
        if (node == null) {
            throw new ach("AttributeNode is null.");
        }
        if (list == null) {
            throw new ach("AttributeList is null.");
        }
        Node node2 = lrq.aad("SFAttributeName", node);
        int n = this.ahl(node2);
        if (SFAttributeTypes.adw(n) != 6) {
            throw new aci("SFVector3Attribute '" + SFAttributeTypes.adx(n) + "' is not a SFVector3Attribute.");
        }
        try {
            agj agj2 = new agj();
            agj2.setType(n);
            node2 = lrq.aad("SFValue", node);
            SFVector3 sFVector3 = lrq.abh(node2);
            if (sFVector3 == null) {
                throw new aci("AttributeValue is null, but should not be.");
            }
            agj2.aat(sFVector3);
            list.add(agj2);
        }
        catch (acf acf2) {
            throw new acf("Parsing of attribute '" + SFAttributeTypes.adx(n) + "' failed.", acf2);
        }
    }

    private aft aab(Node node, int n) {
        String string = lrq.aaa(node, "EnchantmentName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'EnchantmentName' has invalid value.");
        }
        azm azm2 = SFGamelogicInfo.brc(string);
        if (azm2 == null) {
            throw new aci("EnchantmentName '" + string + "' is invalid.");
        }
        float f = lrq.aac(node, "EnchantmentStrength");
        if (f > 100.0f) {
            throw new acf("EnchantmentStrength is too large for attribute '" + SFAttributeTypes.adx(n) + "'");
        }
        if (f < -100.0f) {
            throw new acf("EnchantmentStrength is too small for attribute '" + SFAttributeTypes.adx(n) + "'");
        }
        aft aft2 = new aft();
        aft2.setType(n);
        aft2.aeo(azm2.Type);
        aft2.aai(f);
        aft2.aaa((int[])null);
        return aft2;
    }
}

