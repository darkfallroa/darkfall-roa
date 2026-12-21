// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxe {
    private static final nmk cxgq = new nmk(0, 1, 0);
    private static final Map cxgr = ner.rzk();
    private static final Set cxgs = ner.rzl();
    protected final lwx bika;
    protected SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public lxe() {
        this.bika = new lwx();
    }

    public lxe(lwx lwx2) {
        this.bika = lwx2;
    }

    public final ddq aac(Node node, int n) {
        assert (node != null);
        assert (n > 0);
        try {
            return this.aaa(node, n);
        }
        catch (acf acf2) {
            throw new acf("Parsing of enchantment failed.", acf2);
        }
    }

    protected final List ahx(Node node) {
        Object object;
        int n;
        int n2;
        ArrayList arrayList = ner.dwb(2);
        List list = lrq.aac("SFItem", node);
        if (!list.isEmpty()) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                try {
                    object = this.aad((Node)list.get(n), false);
                    arrayList.add(object);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of item " + n + " failed.", acf2);
                }
            }
        }
        if (!(list = lrq.aac("SFRandomItem", node)).isEmpty()) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                try {
                    object = this.agi((Node)list.get(n));
                    float f = 0.0f;
                    int n3 = object.size();
                    for (int i = 0; i < n3; ++i) {
                        dea dea2 = (dea)object.get(i);
                        f += dea2.Probability;
                    }
                    if ((double)f <= 0.0 || (double)f > 1.0000049999998737) {
                        throw new acf("ProbabilitySum is invalid: " + f);
                    }
                    arrayList.add(object);
                    continue;
                }
                catch (acf acf3) {
                    throw new acf("Parsing of randomitem " + n + " failed.", acf3);
                }
            }
        }
        list = lrq.aac("SFLootTable", node);
        n2 = list.size();
        for (n = 0; n < n2; ++n) {
            object = this.and((Node)list.get(n));
            if (object == null) continue;
            arrayList.add(object);
        }
        return arrayList;
    }

    private rng and(Node node) {
        String string = null;
        try {
            if (!lrq.aae(node, "Name")) {
                nhv.aav(5, "SFLootableItemInfoParser", "parseSFLootTableNode() Skipped a loottable reference with no 'Name' attribute.");
                return null;
            }
            string = lrq.aaa(node, "Name").trim();
            if (string.equals("")) {
                nhv.aav(5, "SFLootableItemInfoParser", "parseSFLootTableNode() Skipped a loottable reference with an empty 'Name' attribute.");
                return null;
            }
            if (!lrq.aae(node, "Probability")) {
                nhv.aav(5, "SFLootableItemInfoParser", "parseSFLootTableNode() Skipped the reference to loottable '" + string + "': it has no 'Probability' attribute.");
                return null;
            }
            float f = lrq.aac(node, "Probability");
            if (!(f > 0.0f) || !(f <= 1.0f)) {
                nhv.aav(5, "SFLootableItemInfoParser", "parseSFLootTableNode() Skipped the reference to loottable '" + string + "': 'Probability' " + f + " is not above 0 and at most 1.");
                return null;
            }
            rng rng2 = this.crt(string);
            if (rng2 == null) {
                return null;
            }
            rng rng3 = rng.aaa(f, rng2, rng2.cond);
            if (rng3 == null) {
                nhv.aav(5, "SFLootableItemInfoParser", "parseSFLootTableNode() Skipped the reference to loottable '" + string + "': it could not be expanded with probability " + f + ".");
                return null;
            }
            return rng3;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFLootableItemInfoParser", "parseSFLootTableNode() Skipped the reference to loottable '" + string + "': " + String.valueOf(exception));
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private rng crt(String string) {
        Map map2 = cxgr;
        synchronized (map2) {
            rng rng2 = (rng)cxgr.get(string);
            if (rng2 != null) {
                return rng2;
            }
            if (cxgs.contains(string)) {
                return null;
            }
            try {
                rng2 = this.cru(string);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFLootableItemInfoParser", "loadLootTable() Loottable '" + string + "' could not be loaded, every reference to it is skipped: " + String.valueOf(exception));
                rng2 = null;
            }
            if (rng2 == null) {
                cxgs.add(string);
            } else {
                cxgr.put(string, rng2);
            }
            return rng2;
        }
    }

    private rng cru(String string) {
        int n;
        Object object;
        String string2 = "xml-files/server/resourcecontainers/loot tables/" + string + ".xml";
        Document document = lrq.bfw(string2);
        lrq.aaa(document, cxgq);
        Node node = lrq.aad("XML", document);
        Node node2 = lrq.aaa("SFLootTable", node);
        if (node2 == null) {
            throw new acf("File '" + string2 + "' has no 'SFLootTable' node.");
        }
        rng rng2 = new rng();
        if (lrq.aae(node2, "LabelResourceName")) {
            object = lrq.aaa(node2, "LabelResourceName");
            n = SFResourceConstants.aql((String)object);
            if (n > 0) {
                rng2.cond = n;
            } else {
                nhv.aav(4, "SFLootableItemInfoParser", "parseLootTableFile() Loottable '" + string + "' has unknown LabelResourceName '" + (String)object + "', it gets no label.");
            }
        }
        object = lrq.aac("SFItem", node2);
        int n2 = object.size();
        for (n = 0; n < n2; ++n) {
            Node node3 = (Node)object.get(n);
            try {
                dea dea2 = this.aad(node3, false);
                if (!lrq.aae(node3, "Weight")) {
                    throw new aci("Attribute 'Weight' is missing.");
                }
                float f = lrq.aac(node3, "Weight");
                if (!(f >= 0.0f)) {
                    throw new aci("Attribute 'Weight' has invalid value " + f + ".");
                }
                dea2.Probability = f;
                rng2.add(dea2);
                continue;
            }
            catch (Exception exception) {
                nhv.aav(5, "SFLootableItemInfoParser", "parseLootTableFile() Skipped item " + n + " '" + lrq.aaf(node3, "ResourceName") + "' of loottable '" + string + "': " + String.valueOf(exception));
            }
        }
        if (rng.aaa(1.0f, rng2, rng2.cond) == null) {
            float f = 0.0f;
            int n3 = rng2.size();
            for (n2 = 0; n2 < n3; ++n2) {
                f += ((dea)rng2.get((int)n2)).Probability;
            }
            nhv.aav(5, "SFLootableItemInfoParser", "parseLootTableFile() Loottable '" + string + "' cannot be used, every reference to it is skipped: it has " + rng2.size() + " valid items whose weights sum to " + f + ", which must be above 0 and at most 1.");
            return null;
        }
        return rng2;
    }

    protected afm[] aak(Node node, String string) {
        List list = lrq.aac("SFAttribute", node);
        if (list.isEmpty()) {
            return null;
        }
        try {
            afm[] afmArray = this.bika.afb(list);
            return afmArray;
        }
        catch (acf acf2) {
            throw new acf("Parsing of attributes for '" + string + "' failed", acf2);
        }
    }

    private ddq aaa(Node node, int n) {
        String string = lrq.aaa(node, "RecipeName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'RecipeName' has invalid value.");
        }
        SFRecipeEnchantment sFRecipeEnchantment = SFEnchantmentConstants.afc(string);
        if (sFRecipeEnchantment == null) {
            throw new aci("RecipeName '" + string + "' is invalid.");
        }
        int n2 = lrq.aab(node, "MagnitudeMultiplier");
        if ((float)n2 > 100.0f) {
            throw new acf("MagnitudeMultiplier is too large for attribute '" + SFAttributeTypes.adx(n) + "'");
        }
        if ((float)n2 < 10.0f) {
            throw new acf("MagnitudeMultiplier is too small for attribute '" + SFAttributeTypes.adx(n) + "'");
        }
        azm azm2 = sFRecipeEnchantment.getEnchantmentInfo();
        float f = azm2.getEnchantmentMagnitude() * (float)n2 / 100.0f;
        ddq ddq2 = new ddq();
        ddq2.AttributeType = n;
        ddq2.twq = sFRecipeEnchantment.Type;
        ddq2.cxh = f;
        return ddq2;
    }

    protected ddq[] aal(Node node, String string) {
        assert (node != null);
        assert (string != null);
        List list = lrq.aac("SFEnchantment", node);
        if (list.isEmpty()) {
            return null;
        }
        ddq[] ddqArray = new ddq[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                int n2 = 0;
                switch (i) {
                    case 0: {
                        n2 = 1584;
                        break;
                    }
                    case 1: {
                        n2 = 1600;
                        break;
                    }
                    default: {
                        throw new acf("Too many 'SFEnchantment' nodes defined.");
                    }
                }
                ddqArray[i] = this.aaa((Node)list.get(i), n2);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Parsing of enchantment " + i + " for resource '" + string + "' failed.", acf2);
            }
        }
        return ddqArray;
    }

    protected dea aad(Node node, boolean bl) {
        String string;
        String string2 = lrq.aaa(node, "ResourceName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string2);
        if (n <= 0) {
            throw new aci("ResourceName '" + string2 + "' is invalid.");
        }
        dea dea2 = new dea();
        dea2.ResourceType = n;
        if (lrq.aae(node, "Quantity")) {
            var6_6 = lrq.aab(node, "Quantity");
            if (var6_6 < 1) {
                throw new aci("Attribute 'Quantity' for resource '" + string2 + "' has invalid value.");
            }
            dea2.gjm = var6_6;
        } else if (lrq.aae(node, "MaxQuantity")) {
            var6_6 = lrq.aab(node, "MaxQuantity");
            if (var6_6 <= 0) {
                throw new aci("Attribute 'MaxQuantity' for resource '" + string2 + "' has invalid value.");
            }
            int n2 = lrq.aab(node, "MinQuantity");
            if (n2 < 0) {
                throw new aci("Attribute 'MinQuantity' for resource '" + string2 + "' has invalid value.");
            }
            if (n2 > var6_6) {
                throw new aci("MinQuantity > MaxQuantity.");
            }
            dea2.ngp = var6_6;
            dea2.ngo = n2;
        }
        if (!bl && lrq.aae(node, "Probability")) {
            float f = lrq.aac(node, "Probability");
            if (f <= 0.0f || f > 1.0f) {
                throw new aci("Attribute 'Probability' for resource '" + string2 + "' has invalid value.");
            }
            dea2.Probability = f;
        }
        if (lrq.aae(node, "ChatNotificationType") && !(string = lrq.aaa(node, "ChatNotificationType")).equals("")) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(string.toUpperCase());
            dea2.tvw = string;
        }
        dea2.caq = this.aak(node, string2);
        dea2.uap = this.aal(node, string2);
        List list = lrq.aac("SFItem", node);
        if (!list.isEmpty()) {
            dea[] deaArray = new dea[list.size()];
            int n3 = list.size();
            for (int i = 0; i < n3; ++i) {
                try {
                    deaArray[i] = this.aad((Node)list.get(i), true);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of item " + i + " for resource '" + string2 + "' failed.", acf2);
                }
            }
            dea2.uaq = deaArray;
        }
        return dea2;
    }

    private List agi(Node node) {
        ArrayList arrayList = ner.dwb(2);
        List list = lrq.aac("SFItem", node);
        if (!list.isEmpty()) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                try {
                    dea dea2 = this.aad((Node)list.get(i), false);
                    arrayList.add(dea2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of randomitem " + i + " failed.", acf2);
                }
            }
        }
        return arrayList;
    }
}

