// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;

public class lnz {
    protected final kkn sh;
    protected dux ResourceTree = hsj.bvJ();

    public lnz() {
        this.sh = new kkn();
    }

    public lnz(kkn kkn2) {
        this.sh = kkn2;
    }

    public final s b(Node node, int n2) {
        assert (node != null);
        assert (n2 > 0);
        try {
            return this.c(node, n2);
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of enchantment failed.", iyg2);
        }
    }

    protected final List eQ(Node node) {
        Object object;
        int n2;
        int n3;
        ArrayList arrayList = kvs.Il(2);
        List list = jqv.h("SFItem", node);
        if (!list.isEmpty()) {
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    object = this.i((Node)list.get(n2), false);
                    arrayList.add(object);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of item " + n2 + " failed.", iyg2);
                }
            }
        }
        if (!(list = jqv.h("SFRandomItem", node)).isEmpty()) {
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                try {
                    object = this.eR((Node)list.get(n2));
                    float f2 = 0.0f;
                    int n4 = object.size();
                    for (int i2 = 0; i2 < n4; ++i2) {
                        imr imr2 = (imr)object.get(i2);
                        f2 += imr2.Probability;
                    }
                    if ((double)f2 <= 0.0 || (double)f2 > 1.0000049999998737) {
                        throw new iyg("ProbabilitySum is invalid: " + f2);
                    }
                    arrayList.add(object);
                    continue;
                }
                catch (iyg iyg3) {
                    throw new iyg("Parsing of randomitem " + n2 + " failed.", iyg3);
                }
            }
        }
        return arrayList;
    }

    protected dsy[] l(Node node, String string) {
        List list = jqv.h("SFAttribute", node);
        if (list.isEmpty()) {
            return null;
        }
        try {
            dsy[] dsyArray = this.sh.bf(list);
            return dsyArray;
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of attributes for '" + string + "' failed", iyg2);
        }
    }

    private s c(Node node, int n2) {
        String string = jqv.e(node, "RecipeName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'RecipeName' has invalid value.");
        }
        SFRecipeEnchantment sFRecipeEnchantment = hwh.mR(string);
        if (sFRecipeEnchantment == null) {
            throw new fwd("RecipeName '" + string + "' is invalid.");
        }
        int n3 = jqv.f(node, "MagnitudeMultiplier");
        if ((float)n3 > 100.0f) {
            throw new iyg("MagnitudeMultiplier is too large for attribute '" + nc.bg(n2) + "'");
        }
        if ((float)n3 < 10.0f) {
            throw new iyg("MagnitudeMultiplier is too small for attribute '" + nc.bg(n2) + "'");
        }
        hek hek2 = sFRecipeEnchantment.getEnchantmentInfo();
        float f2 = hek2.getEnchantmentMagnitude() * (float)n3 / 100.0f;
        s s2 = new s();
        s2.AttributeType = n2;
        s2.P = sFRecipeEnchantment.Type;
        s2.Q = f2;
        return s2;
    }

    protected s[] m(Node node, String string) {
        assert (node != null);
        assert (string != null);
        List list = jqv.h("SFEnchantment", node);
        if (list.isEmpty()) {
            return null;
        }
        s[] sArray = new s[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                int n3 = 0;
                switch (i2) {
                    case 0: {
                        n3 = 1584;
                        break;
                    }
                    case 1: {
                        n3 = 1600;
                        break;
                    }
                    default: {
                        throw new iyg("Too many 'SFEnchantment' nodes defined.");
                    }
                }
                sArray[i2] = this.c((Node)list.get(i2), n3);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Parsing of enchantment " + i2 + " for resource '" + string + "' failed.", iyg2);
            }
        }
        return sArray;
    }

    protected imr i(Node node, boolean bl2) {
        int n2;
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n3 = this.ResourceTree.getType(string);
        if (n3 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        imr imr2 = new imr();
        imr2.ResourceType = n3;
        if (jqv.i(node, "Quantity")) {
            n2 = jqv.f(node, "Quantity");
            if (n2 < 1) {
                throw new fwd("Attribute 'Quantity' for resource '" + string + "' has invalid value.");
            }
            imr2.jW = n2;
        } else if (jqv.i(node, "MaxQuantity")) {
            n2 = jqv.f(node, "MaxQuantity");
            if (n2 <= 0) {
                throw new fwd("Attribute 'MaxQuantity' for resource '" + string + "' has invalid value.");
            }
            int n4 = jqv.f(node, "MinQuantity");
            if (n4 < 0) {
                throw new fwd("Attribute 'MinQuantity' for resource '" + string + "' has invalid value.");
            }
            if (n4 > n2) {
                throw new fwd("MinQuantity > MaxQuantity.");
            }
            imr2.eqC = n2;
            imr2.eqB = n4;
        }
        if (!bl2 && jqv.i(node, "Probability")) {
            float f2 = jqv.g(node, "Probability");
            if (f2 <= 0.0f || f2 > 1.0f) {
                throw new fwd("Attribute 'Probability' for resource '" + string + "' has invalid value.");
            }
            imr2.Probability = f2;
        }
        imr2.jZ = this.l(node, string);
        imr2.iXz = this.m(node, string);
        List list = jqv.h("SFItem", node);
        if (!list.isEmpty()) {
            imr[] imrArray = new imr[list.size()];
            int n5 = list.size();
            for (int i2 = 0; i2 < n5; ++i2) {
                try {
                    imrArray[i2] = this.i((Node)list.get(i2), true);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of item " + i2 + " for resource '" + string + "' failed.", iyg2);
                }
            }
            imr2.iXA = imrArray;
        }
        return imr2;
    }

    private List eR(Node node) {
        ArrayList arrayList = kvs.Il(2);
        List list = jqv.h("SFItem", node);
        if (!list.isEmpty()) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    imr imr2 = this.i((Node)list.get(i2), false);
                    arrayList.add(imr2);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of randomitem " + i2 + " failed.", iyg2);
                }
            }
        }
        return arrayList;
    }
}

