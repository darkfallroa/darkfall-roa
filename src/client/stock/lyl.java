// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoArmorEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoBaneful;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoCreatureAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoProcEffect;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lyl {
    public static final nmk bing = new nmk(0, 1, 0);
    private SFListItemTree caw = SFGamelogicInfo.sbv();
    private SFListItemTree kps = SFGamelogicInfo.sbz();
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public void bkj(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        Class[] classArray = new Class[]{SFEnchantmentInfoArmorEffect.class, SFEnchantmentInfoProcEffect.class, SFEnchantmentInfoAddEffect.class, SFEnchantmentInfoBaneful.class, SFEnchantmentInfoCreatureAlteration.class, SFEnchantmentInfoItemAlteration.class};
        xStream.allowTypes(classArray);
        xStream.omitField(SFEnchantmentInfoProcEffect.class, "EffectName");
        xStream.omitField(SFEnchantmentInfoProcEffect.class, "Magnitude");
        xStream.omitField(SFEnchantmentInfoArmorEffect.class, "EffectName");
        xStream.omitField(SFEnchantmentInfoArmorEffect.class, "Magnitude");
        xStream.omitField(SFEnchantmentInfoAddEffect.class, "EffectType");
        xStream.omitField(SFEnchantmentInfoBaneful.class, "ResourceTypes");
        xStream.omitField(SFEnchantmentInfoCreatureAlteration.class, "AttributeType");
        xStream.omitField(SFEnchantmentInfoCreatureAlteration.class, "EffectType");
        xStream.omitField(SFEnchantmentInfoItemAlteration.class, "AttributeType");
        xStream.processAnnotations(classArray);
        String string2 = null;
        try {
            string2 = lqq.bex(string);
        }
        catch (Exception exception) {
            throw new acr("Parsing of file '" + string + "' failed.", exception);
        }
        Map map2 = SFGamelogicInfo.scf();
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (azm azm2 : list) {
            if (azm2 instanceof SFEnchantmentInfoAddEffect) {
                var10_11 = (SFEnchantmentInfoAddEffect)azm2;
                var11_12 = this.caw.arm(var10_11.EffectName);
                if (var11_12 <= 0) {
                    throw new aci("EffectName '" + var10_11.EffectName + "' is invalid.");
                }
                int n = this.kps.arm(var10_11.SkillName);
                if (n <= 0) {
                    throw new aci("SkillName '" + var10_11.SkillName + "' is invalid.");
                }
                var10_11.EffectType = var11_12;
                var10_11.SkillType = n;
                var10_11.EffectName = null;
                var10_11.SkillName = null;
            } else if (azm2 instanceof SFEnchantmentInfoArmorEffect) {
                var10_11 = (SFEnchantmentInfoArmorEffect)azm2;
                var11_12 = this.kps.arm(((SFEnchantmentInfoArmorEffect)var10_11).SkillName);
                if (var11_12 <= 0) {
                    throw new aci("SkillName '" + ((SFEnchantmentInfoArmorEffect)var10_11).SkillName + "' is invalid.");
                }
                ((SFEnchantmentInfoArmorEffect)var10_11).SkillType = var11_12;
            } else if (azm2 instanceof SFEnchantmentInfoBaneful) {
                var10_11 = (SFEnchantmentInfoBaneful)azm2;
                ((SFEnchantmentInfoBaneful)var10_11).ResourceTypes = new int[((SFEnchantmentInfoBaneful)var10_11).ResourceNames.length];
                int n = ((SFEnchantmentInfoBaneful)var10_11).ResourceNames.length;
                for (var11_12 = 0; var11_12 < n; ++var11_12) {
                    int n2 = this.ResourceTree.arm(((SFEnchantmentInfoBaneful)var10_11).ResourceNames[var11_12]);
                    if (n2 <= 0) {
                        throw new aci("ResourceName '" + ((SFEnchantmentInfoBaneful)var10_11).ResourceNames[var11_12] + "' is invalid.");
                    }
                    ((SFEnchantmentInfoBaneful)var10_11).ResourceTypes[var11_12] = n2;
                }
                ((SFEnchantmentInfoBaneful)var10_11).ResourceNames = null;
            } else if (azm2 instanceof SFEnchantmentInfoCreatureAlteration) {
                var10_11 = (SFEnchantmentInfoCreatureAlteration)azm2;
                var11_12 = SFAttributeTypes.ace(((SFEnchantmentInfoCreatureAlteration)var10_11).AttributeName);
                if (var11_12 <= 0) {
                    throw new aci("AttributeName '" + ((SFEnchantmentInfoCreatureAlteration)var10_11).AttributeName + "' is invalid.");
                }
                nfl nfl2 = (nfl)this.caw.brf(((SFEnchantmentInfoCreatureAlteration)var10_11).EffectName);
                if (nfl2 == null) {
                    throw new aci("EffectName '" + ((SFEnchantmentInfoCreatureAlteration)var10_11).EffectName + "' is invalid.");
                }
                neh[] nehArray = nfl2.sau();
                if (nehArray == null || nehArray.length == 0) {
                    throw new aci("Effect '" + ((SFEnchantmentInfoCreatureAlteration)var10_11).EffectName + "' has no attributealterations.");
                }
                ((SFEnchantmentInfoCreatureAlteration)var10_11).AttributeType = var11_12;
                ((SFEnchantmentInfoCreatureAlteration)var10_11).EffectType = nfl2.getType();
                ((SFEnchantmentInfoCreatureAlteration)var10_11).AttributeName = null;
                ((SFEnchantmentInfoCreatureAlteration)var10_11).EffectName = null;
            } else if (azm2 instanceof SFEnchantmentInfoItemAlteration) {
                var10_11 = (SFEnchantmentInfoItemAlteration)azm2;
                var11_12 = SFAttributeTypes.ace(((SFEnchantmentInfoItemAlteration)var10_11).AttributeName);
                if (var11_12 <= 0) {
                    throw new aci("AttributeName '" + ((SFEnchantmentInfoItemAlteration)var10_11).AttributeName + "' is invalid.");
                }
                ((SFEnchantmentInfoItemAlteration)var10_11).AttributeType = var11_12;
                ((SFEnchantmentInfoItemAlteration)var10_11).AttributeName = null;
            }
            azm2.validate();
            if (map2.containsKey(azm2.Type)) {
                throw new aci("EnchantmentInfo '" + azm2.Name + "' already exists.");
            }
            map2.put(azm2.Type, azm2);
        }
    }

    public void bkk(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFResourceGroup.class});
        xStream.omitField(SFResourceGroup.class, "ResourceTypes");
        xStream.processAnnotations(SFResourceGroup.class);
        String string2 = null;
        try {
            string2 = lqq.bex(string);
        }
        catch (Exception exception) {
            throw new acr("Parsing of file '" + string + "' failed.", exception);
        }
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (SFResourceGroup sFResourceGroup : list) {
            sFResourceGroup.ResourceTypes = new int[sFResourceGroup.ResourceNames.length];
            int n = sFResourceGroup.ResourceNames.length;
            for (int i = 0; i < n; ++i) {
                int n2 = this.ResourceTree.arm(sFResourceGroup.ResourceNames[i]);
                if (n2 <= 0) {
                    throw new aci("ResourceName '" + sFResourceGroup.ResourceNames[i] + "' is invalid.");
                }
                sFResourceGroup.ResourceTypes[i] = n2;
            }
            sFResourceGroup.ResourceNames = null;
            sFResourceGroup.setValidationFlags();
            if (dho.arb(sFResourceGroup.Name)) {
                throw new aci("ResourceGroup '" + sFResourceGroup.Name + "' already exists.");
            }
            dho.aaa(sFResourceGroup);
        }
    }

    public void bkl(String string) {
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bing);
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
                    String string3 = "xml-files/common/enchanting/" + string2;
                    this.bkn(string3);
                    continue;
                }
                catch (acf acf2) {
                    throw new acf("Parsing of craftingrecipefile " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    public void bkm(String string) {
        Object object2;
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        Class[] classArray = new Class[]{SFEnchantmentInfoAddEffect.class, SFEnchantmentInfoBaneful.class, SFEnchantmentInfoCreatureAlteration.class, SFEnchantmentInfoItemAlteration.class};
        xStream.allowTypes(classArray);
        xStream.omitField(SFEnchantmentInfoAddEffect.class, "EffectType");
        xStream.omitField(SFEnchantmentInfoBaneful.class, "ResourceTypes");
        xStream.omitField(SFEnchantmentInfoCreatureAlteration.class, "AttributeType");
        xStream.omitField(SFEnchantmentInfoItemAlteration.class, "AttributeType");
        xStream.processAnnotations(classArray);
        Map map2 = SFGamelogicInfo.scf();
        ArrayList arrayList = ner.rzj();
        for (Object object2 : map2.values()) {
            if (object2 instanceof SFEnchantmentInfoAddEffect) {
                var8_8 = (SFEnchantmentInfoAddEffect)object2;
                ((SFEnchantmentInfoAddEffect)var8_8).EffectName = ((SFEnchantmentInfoAddEffect)var8_8).getEffectName();
            } else if (object2 instanceof SFEnchantmentInfoBaneful) {
                var8_8 = (SFEnchantmentInfoBaneful)object2;
                ((SFEnchantmentInfoBaneful)var8_8).ResourceNames = new String[((SFEnchantmentInfoBaneful)var8_8).ResourceTypes.length];
                int n = ((SFEnchantmentInfoBaneful)var8_8).ResourceNames.length;
                for (int i = 0; i < n; ++i) {
                    ((SFEnchantmentInfoBaneful)var8_8).ResourceNames[i] = this.ResourceTree.dww(((SFEnchantmentInfoBaneful)var8_8).ResourceTypes[i]);
                }
            } else if (object2 instanceof SFEnchantmentInfoCreatureAlteration) {
                var8_8 = (SFEnchantmentInfoCreatureAlteration)object2;
                ((SFEnchantmentInfoCreatureAlteration)var8_8).AttributeName = ((SFEnchantmentInfoCreatureAlteration)var8_8).getAttributeName();
            } else if (object2 instanceof SFEnchantmentInfoItemAlteration) {
                var8_8 = (SFEnchantmentInfoItemAlteration)object2;
                ((SFEnchantmentInfoItemAlteration)var8_8).AttributeName = ((SFEnchantmentInfoItemAlteration)var8_8).getAttributeName();
            }
            arrayList.add(object2);
        }
        String string2 = xStream.toXML(arrayList);
        object2 = lrq.bfy(string2);
        lrr.aaa((Document)object2, new lqo(string));
    }

    private void bkn(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        Class[] classArray = new Class[]{SFRecipeEnchantment.class, SFRecipeTransmutation.class};
        xStream.allowTypes(classArray);
        xStream.omitField(dej.class, "Ingredients");
        xStream.omitField(dej.class, "RareIngredient");
        xStream.omitField(SFRecipeEnchantment.class, "EnchantmentType");
        xStream.omitField(SFRecipeTransmutation.class, "TargetResourceType");
        xStream.omitField(SFRecipeTransmutation.class, "TargetResourceTypes");
        xStream.processAnnotations(classArray);
        String string2 = null;
        try {
            string2 = lqq.bex(string);
        }
        catch (Exception exception) {
            throw new acr("Parsing of file '" + string + "' failed.", exception);
        }
        Map map2 = SFGamelogicInfo.scd();
        Map map3 = SFGamelogicInfo.sce();
        Map map4 = SFGamelogicInfo.scg();
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (dej dej2 : list) {
            int n;
            Object object2;
            Object object3;
            if (dej2 instanceof SFRecipeEnchantment) {
                object3 = (SFRecipeEnchantment)dej2;
                object2 = SFGamelogicInfo.brc(((SFRecipeEnchantment)object3).EnchantmentName);
                if (object2 == null) {
                    throw new aci("EnchantmentName '" + ((SFRecipeEnchantment)object3).EnchantmentName + "' is invalid.");
                }
                ((SFRecipeEnchantment)object3).EnchantmentType = ((azm)object2).Type;
            } else if (dej2 instanceof SFRecipeTransmutation) {
                object3 = (SFRecipeTransmutation)dej2;
                if (((SFRecipeTransmutation)object3).TargetResourceNames != null) {
                    if (((SFRecipeTransmutation)object3).TargetResourceName != null || ((SFRecipeTransmutation)object3).TargetResourceNames.length == 0) {
                        throw new aci("RecipeTransmutation '" + ((SFRecipeTransmutation)object3).Name + "' needs either TargetResourceName or a non-empty TargetResourceNames.");
                    }
                    ((SFRecipeTransmutation)object3).gcx = new int[((SFRecipeTransmutation)object3).TargetResourceNames.length];
                    int n2 = ((SFRecipeTransmutation)object3).TargetResourceNames.length;
                    for (int i = 0; i < n2; ++i) {
                        int n3 = this.ResourceTree.arm(((SFRecipeTransmutation)object3).TargetResourceNames[i]);
                        if (n3 <= 0) {
                            throw new aci("TargetResourceNames '" + ((SFRecipeTransmutation)object3).TargetResourceNames[i] + "' is invalid.");
                        }
                        for (int j = 0; j < i; ++j) {
                            if (this.ResourceTree.dxi(((SFRecipeTransmutation)object3).gcx[j]) != this.ResourceTree.dxi(n3)) continue;
                            throw new aci("RecipeTransmutation '" + ((SFRecipeTransmutation)object3).Name + "' has two targets of the same weapon type: '" + ((SFRecipeTransmutation)object3).TargetResourceNames[j] + "' and '" + ((SFRecipeTransmutation)object3).TargetResourceNames[i] + "'.");
                        }
                        ((SFRecipeTransmutation)object3).gcx[i] = n3;
                    }
                    if (SFRecipeTransmutation.getGemRecipe(((SFRecipeTransmutation)object3).ResourceGroupName) != null) {
                        throw new aci("RecipeTransmutation '" + ((SFRecipeTransmutation)object3).Name + "' uses ResourceGroupName '" + ((SFRecipeTransmutation)object3).ResourceGroupName + "' of another transmute gem recipe.");
                    }
                    ((SFRecipeTransmutation)object3).TargetResourceNames = null;
                } else {
                    ((SFRecipeTransmutation)object3).TargetResourceType = this.ResourceTree.arm(((SFRecipeTransmutation)object3).TargetResourceName);
                    if (((SFRecipeTransmutation)object3).TargetResourceType <= 0) {
                        throw new aci("TargetResourceName '" + ((SFRecipeTransmutation)object3).TargetResourceName + "' is invalid.");
                    }
                }
                ((SFRecipeTransmutation)object3).TargetResourceName = null;
            }
            dej2.RareIngredient = new ddz();
            dej2.RareIngredient.ResourceType = this.ResourceTree.arm(dej2.RareIngredientResourceName);
            if (dej2.RareIngredient.ResourceType <= 0) {
                throw new aci("RareIngredientResourceName '" + dej2.RareIngredientResourceName + "' is invalid.");
            }
            dej2.RareIngredient.gjm = 1;
            dej2.Ingredients = new ddz[dej2.IngredientResourceNames.length];
            int n4 = dej2.Ingredients.length;
            for (n = 0; n < n4; ++n) {
                dej2.Ingredients[n] = new ddz();
                dej2.Ingredients[n].ResourceType = this.ResourceTree.arm(dej2.IngredientResourceNames[n]);
                if (dej2.Ingredients[n].ResourceType <= 0) {
                    throw new aci("IngredientResourceName '" + dej2.IngredientResourceNames[n] + "' is invalid.");
                }
                dej2.Ingredients[n].gjm = 5;
            }
            dej2.IngredientResourceTypes = new int[4];
            dej2.IngredientResourceTypes[0] = dej2.RareIngredient.ResourceType;
            n4 = dej2.Ingredients.length;
            for (n = 0; n < n4; ++n) {
                dej2.IngredientResourceTypes[n + 1] = dej2.Ingredients[n].ResourceType;
            }
            object3 = dho.arc(dej2.ResourceGroupName);
            if (object3 == null) {
                throw new aci("ResourceGroupName '" + dej2.ResourceGroupName + "' is invalid.");
            }
            dej2.IngredientResourceNames = null;
            dej2.RareIngredientResourceName = null;
            dej2.validate();
            if (dej2 instanceof SFRecipeEnchantment) {
                object2 = (SFRecipeEnchantment)dej2;
                azm azm2 = ((SFRecipeEnchantment)object2).getEnchantmentInfo();
                if (((SFResourceGroup)object3).NeedsPrefixEnchantmentName && azm2.PrefixName == null) {
                    throw new acf("Recipe '" + dej2.Name + "' has targetgroup that needs prefixname but enchantmentinfo has null prefixname.");
                }
                if (((SFResourceGroup)object3).NeedsPostfixEnchantmentName && azm2.PostfixName == null) {
                    throw new acf("Recipe '" + dej2.Name + "' has targetgroup that needs postfixname but enchantmentinfo has null postfixname.");
                }
                if (map2.containsKey(dej2.Type)) {
                    throw new aci("RecipeEnchantment '" + dej2.Name + "' already exists.");
                }
                map2.put(dej2.Type, (SFRecipeEnchantment)dej2);
                continue;
            }
            if (map3.containsKey(dej2.Type)) {
                throw new aci("RecipeTransmutation '" + dej2.Name + "' already exists.");
            }
            object2 = (SFRecipeTransmutation)dej2;
            map3.put(dej2.Type, object2);
            if (((SFRecipeTransmutation)object2).isGemRecipe()) continue;
            map4.put(((SFRecipeTransmutation)object2).TargetResourceType, ((SFRecipeTransmutation)object2).Type);
        }
    }

    public final void bko(String string) {
        if (string == null) {
            throw new ach("FileName is null.");
        }
        try {
            Document document = lrq.bfw(string);
            lrq.aaa(document, bing);
            Node node = lrq.aad("XML", document);
            List list = lrq.aac("SFEnchantableGemInfo", node);
            if (!list.isEmpty()) {
                int n = list.size();
                for (int i = 0; i < n; ++i) {
                    Node node2 = (Node)list.get(i);
                    Node node3 = lrq.aad("SFGemResourceName", node2);
                    String string2 = lrq.aay(node3);
                    if (string2 == null || string2.trim().equals("")) {
                        throw new aci("Node 'SFGemResourceName' has invalid value.");
                    }
                    Node node4 = lrq.aad("SFMaxQuality", node2);
                    float f = lrq.aba(node4);
                    if (f < 0.0f || f > 5.0f) {
                        throw new aci("Node 'SFMaxQuality' has incorrect value for Gem '" + string2 + "'");
                    }
                    Node node5 = lrq.aad("SFTargetResourceName", node2);
                    String string3 = lrq.aay(node5);
                    if (string3 == null || string3.trim().equals("")) {
                        throw new aci("Node 'SFTargetResourceName' has incorrect value for Gem '" + string2 + "'");
                    }
                    Node node6 = lrq.aad("SFCost", node2);
                    int n2 = lrq.abd(node6);
                    if ((float)n2 < 0.0f) {
                        throw new aci("Node 'SFCost' is negative");
                    }
                    SFEnchantmentConstants.aaa(string2, f, string3, n2);
                }
            }
        }
        catch (acf acf2) {
            throw new acf("Parsing of file '" + string + "' failed.", acf2);
        }
    }
}

