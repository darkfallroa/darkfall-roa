// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ibf {
    public static final hhc eln = new hhc(0, 1, 0);
    private dux ResourceTree = hsj.bvJ();
    private dux Xl = hsj.bvK();
    private List iIA = kvs.Il(5);

    public void np(String string) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            NodeList nodeList = document.getElementsByTagName("FileName");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n2 = nodeList.getLength();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    Node node = nodeList.item(i2);
                    String string2 = jqv.dJ(node);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new fwd("Node 'FileName' has invalid value.");
                    }
                    int n3 = arc.aTY;
                    String string3 = jqv.j(node, "SkillName");
                    if (string3 != null && (n3 = this.Xl.getType(string3)) <= 0) {
                        throw new fwd("SkillName '" + string3 + "' is invalid.");
                    }
                    String string4 = "xml-files/common/crafting/" + string2;
                    this.C(string4, n3);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of recipecraftingfile " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private void C(String string, int n2) {
        try {
            Document document = jqv.pK(string);
            jqv.c(document, eln);
            NodeList nodeList = document.getElementsByTagName("SFRecipe");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = euj.rA(n2);
            if (map2 == null) {
                throw new iyg("No craftingrecipemap mapped to skill '" + this.Xl.getName(n2) + "'");
            }
            int n3 = nodeList.getLength();
            for (int i2 = 0; i2 < n3; ++i2) {
                aax aax2 = this.de(nodeList.item(i2));
                Integer n4 = new Integer(aax2.br());
                if (map2.containsKey(n4)) {
                    throw new arb("A crafting recipe for '" + aax2.getResourceName() + "' already exists.");
                }
                map2.put(n4, aax2);
            }
        }
        catch (iyg iyg2) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg2);
        }
    }

    private aax de(Node node) {
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        int n3 = jqv.f(node, "Quantity");
        if (n3 <= 0) {
            throw new fwd("Attribute 'Quantity' has invalid value.");
        }
        float f2 = jqv.g(node, "Difficulty");
        if (f2 < -1.0f || f2 > 1.0f) {
            throw new fwd("Attribute 'Difficulty' has invalid value.");
        }
        float f3 = jqv.g(node, "DurationMultiplier");
        if (f3 <= 0.0f) {
            throw new fwd("Attribute 'DurationMultiplier' has invalid value.");
        }
        String string2 = jqv.e(node, "RequiredResourceName");
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Attribute 'RequiredResourceName' has invalid value.");
        }
        int n4 = this.ResourceTree.getType(string2);
        if (n4 <= 0) {
            throw new fwd("RequiredResourceName '" + string2 + "' is invalid.");
        }
        if (!this.ResourceTree.isDescendant(n4, lft.kYb)) {
            throw new fwd("RequiredResource '" + string2 + "' is not a '" + this.ResourceTree.getName(lft.kYb) + "'");
        }
        aax aax2 = new aax();
        aax2.S(n2);
        aax2.aa(n3);
        aax2.aA(f2);
        aax2.aB(f3);
        aax2.cO(n4);
        List list = jqv.h("SFRequiredSkill", node);
        if (list != null && !list.isEmpty()) {
            jhw[] jhwArray = new jhw[list.size()];
            boolean bl2 = false;
            int n5 = jhwArray.length;
            for (int i2 = 0; i2 < n5; ++i2) {
                try {
                    jhwArray[i2] = this.dg((Node)list.get(i2));
                    if (!jhwArray[i2].jAE) continue;
                    if (bl2) {
                        throw new fwd("More than one requiredskill has UseInCraftingCheck flag set to true.");
                    }
                    bl2 = true;
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("RequiredSkill " + i2 + " for resource '" + aax2.getResourceName() + "' could not be parsed.", iyg2);
                }
            }
            aax2.a(jhwArray);
        }
        this.a(node, aax2);
        return aax2;
    }

    private void a(Node node, aax aax2) {
        List list = jqv.h("SFIngredient", node);
        if (list == null || list.isEmpty()) {
            throw new arb("No 'SFIngredient' nodes found.");
        }
        this.iIA.clear();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                hou hou2 = this.df((Node)list.get(i2));
                this.iIA.add(hou2);
                continue;
            }
            catch (iyg iyg2) {
                throw new iyg("Ingredient " + i2 + " for resource '" + aax2.getResourceName() + "' could not be parsed.", iyg2);
            }
        }
        Collections.sort(this.iIA);
        hou[] houArray = this.iIA.toArray(new hou[this.iIA.size()]);
        aax2.Ingredients = houArray;
    }

    private hou df(Node node) {
        String string = jqv.e(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'ResourceName' has invalid value.");
        }
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            throw new fwd("ResourceName '" + string + "' is invalid.");
        }
        int n3 = jqv.f(node, "Quantity");
        if (n3 <= 0) {
            throw new fwd("Attribute 'Quantity' has invalid value.");
        }
        float f2 = jqv.g(node, "FractionLoss");
        if (f2 < 0.0f || f2 > 10.0f) {
            throw new fwd("Attribute 'FractionLoss' has invalid value.");
        }
        if (!lft.Kr(n2)) {
            throw new fwd("Resource '" + string + "' is not stackable.");
        }
        hou hou2 = new hou();
        hou2.ResourceType = n2;
        hou2.jW = n3;
        hou2.itE = f2;
        return hou2;
    }

    private jhw dg(Node node) {
        String string = jqv.e(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new fwd("Attribute 'SkillName' has invalid value.");
        }
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            throw new fwd("SkillName '" + string + "' is invalid.");
        }
        float f2 = jqv.g(node, "SkillLevel");
        if (f2 <= 0.0f) {
            throw new fwd("Attribute 'SkillLevel' has invalid value.");
        }
        float f3 = jqv.g(node, "InheritancePortion");
        if (f3 < 0.0f || f3 > 25.0f) {
            throw new fwd("Attribute 'InheritancePortion' has invalid value.");
        }
        boolean bl2 = jqv.h(node, "UseInCraftingCheck");
        jhw jhw2 = new jhw();
        jhw2.SkillType = n2;
        jhw2.SkillLevel = f2;
        jhw2.iVx = f3;
        jhw2.jAE = bl2;
        return jhw2;
    }
}

