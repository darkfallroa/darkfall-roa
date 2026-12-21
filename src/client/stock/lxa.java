// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lxa {
    public static final nmk bijl = new nmk(0, 1, 0);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private SFListItemTree kps = SFGamelogicInfo.sbz();
    private List bijm = ner.dwb(5);

    public void bjo(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bijl);
            NodeList nodeList = document.getElementsByTagName("FileName");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n = nodeList.getLength();
            for (int i = 0; i < n; ++i) {
                try {
                    Node node = nodeList.item(i);
                    String string2 = lrq.aay(node);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Node 'FileName' has invalid value.");
                    }
                    int n2 = SFSkillConstants.wgv;
                    String string3 = lrq.aaf(node, "SkillName");
                    if (string3 != null && (n2 = this.kps.arm(string3)) <= 0) {
                        throw new aci("SkillName '" + string3 + "' is invalid.");
                    }
                    String string4 = "xml-files/common/crafting/" + string2;
                    this.abg(string4, n2);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of recipecraftingfile " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private void abg(String string, int n) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bijl);
            NodeList nodeList = document.getElementsByTagName("SFRecipe");
            if (nodeList.getLength() == 0) {
                return;
            }
            int n2 = nodeList.getLength();
            for (int i = 0; i < n2; ++i) {
                deh deh2 = this.ahr(nodeList.item(i));
                Map map2 = dhc.bwe(deh2.igb()[0].SkillType);
                if (map2 == null) {
                    throw new acf("No craftingrecipemap mapped to skill '" + this.kps.dww(n) + "'");
                }
                Integer n3 = new Integer(deh2.getResourceType());
                if (map2.containsKey(n3)) {
                    throw new aco("A crafting recipe for '" + deh2.igd() + "' already exists.");
                }
                map2.put(n3, deh2);
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }

    private deh ahr(Node node) {
        List list;
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        int n2 = lrq.aab(node, "Quantity");
        if (n2 <= 0) {
            throw new aci("Attribute 'Quantity' has invalid value.");
        }
        float f = lrq.aac(node, "Difficulty");
        if (f < -1.0f || f > 1.0f) {
            throw new aci("Attribute 'Difficulty' has invalid value.");
        }
        float f2 = lrq.aac(node, "DurationMultiplier");
        if (f2 <= 0.0f) {
            throw new aci("Attribute 'DurationMultiplier' has invalid value.");
        }
        String string2 = lrq.aaa(node, "RequiredResourceName");
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Attribute 'RequiredResourceName' has invalid value.");
        }
        int n3 = this.ResourceTree.arm(string2);
        if (n3 <= 0) {
            throw new aci("RequiredResourceName '" + string2 + "' is invalid.");
        }
        if (!this.ResourceTree.adz(n3, SFResourceConstants.ucl)) {
            throw new aci("RequiredResource '" + string2 + "' is not a '" + this.ResourceTree.dww(SFResourceConstants.ucl) + "'");
        }
        boolean bl = false;
        String string3 = lrq.aaf(node, "Unlockable");
        if (string3 != null) {
            bl = Boolean.valueOf(string3.trim());
        }
        deh deh2 = new deh();
        deh2.aai(n);
        deh2.akx(n2);
        deh2.akb(f);
        deh2.akc(f2);
        deh2.bqk(n3);
        deh2.aqo(bl);
        String string4 = lrq.aaf(node, "UnlockItemName");
        if (string4 != null && !string4.trim().equals("")) {
            deh2.cfy(string4.trim());
        }
        String string5 = lrq.aaf(node, "BonusResourceName");
        String string6 = lrq.aaf(node, "BonusChance");
        if (string5 != null && !string5.trim().equals("")) {
            int n4 = this.ResourceTree.arm(string5.trim());
            float f3 = 0.0f;
            try {
                if (string6 != null) {
                    f3 = Float.parseFloat(string6.trim());
                }
            }
            catch (NumberFormatException numberFormatException) {
                f3 = 0.0f;
            }
            if (n4 <= 0 || f3 <= 0.0f || f3 > 1.0f) {
                nhv.aav(5, "SFCraftingRecipeParser", "parseSFRecipeNode() Recipe for '" + this.ResourceTree.dww(n) + "' has an invalid bonus (BonusResourceName='" + string5 + "' BonusChance='" + string6 + "'). The bonus is ignored.");
            } else {
                deh2.fdf(n4);
                deh2.bfs(f3);
            }
        }
        if ((list = lrq.aac("SFRequiredSkill", node)) != null && !list.isEmpty()) {
            dek[] dekArray = new dek[list.size()];
            boolean bl2 = false;
            int n5 = dekArray.length;
            for (int i = 0; i < n5; ++i) {
                try {
                    dekArray[i] = this.aht((Node)list.get(i));
                    if (!dekArray[i].ubs) continue;
                    if (bl2) {
                        throw new aci("More than one requiredskill has UseInCraftingCheck flag set to true.");
                    }
                    bl2 = true;
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("RequiredSkill " + i + " for resource '" + deh2.igd() + "' could not be parsed.", acf2);
                }
            }
            deh2.aaa(dekArray);
        }
        this.aaa(node, deh2);
        return deh2;
    }

    private void aaa(Node node, deh deh2) {
        Object object;
        List list = lrq.aac("SFIngredient", node);
        if (list == null || list.isEmpty()) {
            throw new aco("No 'SFIngredient' nodes found.");
        }
        this.bijm.clear();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            try {
                object = this.ahs((Node)list.get(i));
                this.bijm.add(object);
                continue;
            }
            catch (acf acf2) {
                throw new acf("Ingredient " + i + " for resource '" + deh2.igd() + "' could not be parsed.", acf2);
            }
        }
        Collections.sort(this.bijm);
        ddz[] ddzArray = this.bijm.toArray(new ddz[this.bijm.size()]);
        deh2.Ingredients = ddzArray;
        this.aaa(ddzArray, deh2);
        List list2 = lrq.aac("SFCombination", node);
        if (list2 != null && !list2.isEmpty()) {
            object = new ArrayList();
            int n2 = list2.size();
            for (int i = 0; i < n2; ++i) {
                if (object.size() >= 7) {
                    nhv.aav(5, "SFCraftingRecipeParser", "parseSFRecipeNode() Recipe for '" + deh2.igd() + "' has more than 8 combinations. The rest are ignored.");
                    break;
                }
                List list3 = lrq.aac("SFIngredient", (Node)list2.get(i));
                if (list3 == null || list3.isEmpty()) {
                    nhv.aav(5, "SFCraftingRecipeParser", "parseSFRecipeNode() Combination " + i + " of '" + deh2.igd() + "' has no ingredients and is ignored.");
                    continue;
                }
                try {
                    ArrayList<ddz> arrayList = new ArrayList<ddz>();
                    int n3 = list3.size();
                    for (int j = 0; j < n3; ++j) {
                        arrayList.add(this.ahs((Node)list3.get(j)));
                    }
                    Collections.sort(arrayList);
                    ddz[] ddzArray2 = arrayList.toArray(new ddz[arrayList.size()]);
                    this.aaa(ddzArray2, deh2);
                    object.add(ddzArray2);
                    continue;
                }
                catch (acf acf3) {
                    nhv.aav(5, "SFCraftingRecipeParser", "parseSFRecipeNode() Combination " + i + " of '" + deh2.igd() + "' could not be parsed and is ignored: " + acf3.getMessage());
                }
            }
            if (!object.isEmpty()) {
                deh2.aaa((ddz[][])object.toArray((T[])new ddz[object.size()][]));
            }
        }
    }

    private void aaa(ddz[] ddzArray, deh deh2) {
        for (int i = 5; i < ddzArray.length; ++i) {
            if (ddzArray[i].cona == null) continue;
            nhv.aav(5, "SFCraftingRecipeParser", "checkSlotLimit() Recipe for '" + deh2.igd() + "': ingredient '" + ddzArray[i].ifu() + "' is slot " + (i + 1) + " and only the first 5 slots can have alternatives. Its alternatives are ignored.");
            ddzArray[i].cona = null;
        }
    }

    private ddz ahs(Node node) {
        String string = lrq.aaa(node, "ResourceName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'ResourceName' has invalid value.");
        }
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            throw new aci("ResourceName '" + string + "' is invalid.");
        }
        int n2 = lrq.aab(node, "Quantity");
        if (n2 <= 0) {
            throw new aci("Attribute 'Quantity' has invalid value.");
        }
        float f = lrq.aac(node, "FractionLoss");
        if (f < 0.0f || f > 10.0f) {
            throw new aci("Attribute 'FractionLoss' has invalid value.");
        }
        if (!SFResourceConstants.buv(n)) {
            throw new aci("Resource '" + string + "' is not stackable.");
        }
        ddz ddz2 = new ddz();
        ddz2.ResourceType = n;
        ddz2.gjm = n2;
        ddz2.uao = f;
        List list = lrq.aac("SFAlternative", node);
        if (list != null && !list.isEmpty()) {
            int n3;
            ArrayList<Integer> arrayList = new ArrayList<Integer>();
            int n4 = list.size();
            for (n3 = 0; n3 < n4; ++n3) {
                int n5;
                String string2 = lrq.aaf((Node)list.get(n3), "ResourceName");
                int n6 = n5 = string2 == null ? -1 : this.ResourceTree.arm(string2.trim());
                if (n5 <= 0 || n5 == n || arrayList.contains(n5) || !SFResourceConstants.buv(n5)) {
                    nhv.aav(5, "SFCraftingRecipeParser", "parseSFIngredientNode() Alternative '" + string2 + "' for ingredient '" + string + "' is unknown, repeated or not stackable and is ignored.");
                    continue;
                }
                if (arrayList.size() >= 15) {
                    nhv.aav(5, "SFCraftingRecipeParser", "parseSFIngredientNode() Ingredient '" + string + "' has more than 15 alternatives. The rest are ignored.");
                    break;
                }
                arrayList.add(n5);
            }
            if (!arrayList.isEmpty()) {
                ddz2.cona = new int[arrayList.size()];
                for (n3 = 0; n3 < ddz2.cona.length; ++n3) {
                    ddz2.cona[n3] = (Integer)arrayList.get(n3);
                }
            }
        }
        return ddz2;
    }

    private dek aht(Node node) {
        String string = lrq.aaa(node, "SkillName");
        if (string == null || string.trim().equals("")) {
            throw new aci("Attribute 'SkillName' has invalid value.");
        }
        int n = this.kps.arm(string);
        if (n <= 0) {
            throw new aci("SkillName '" + string + "' is invalid.");
        }
        float f = lrq.aac(node, "SkillLevel");
        if (f <= 0.0f) {
            throw new aci("Attribute 'SkillLevel' has invalid value.");
        }
        float f2 = lrq.aac(node, "InheritancePortion");
        if (f2 < 0.0f || f2 > 2000.0f) {
            throw new aci("Attribute 'InheritancePortion' has invalid value.");
        }
        boolean bl = lrq.aad(node, "UseInCraftingCheck");
        dek dek2 = new dek();
        dek2.SkillType = n;
        dek2.SkillLevel = f;
        dek2.ubr = f2;
        dek2.ubs = bl;
        return dek2;
    }
}

