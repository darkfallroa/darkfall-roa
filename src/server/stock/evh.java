// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoAddEffect;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoBaneful;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoCreatureAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;

public class evh {
    public static final hhc eln = new hhc(0, 1, 0);
    private dux si = hsj.bvG();
    private dux Xl = hsj.bvK();
    private dux ResourceTree = hsj.bvJ();

    public void is(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(SFEnchantmentInfoAddEffect.class, "EffectType");
        xStream.omitField(SFEnchantmentInfoBaneful.class, "ResourceTypes");
        xStream.omitField(SFEnchantmentInfoCreatureAlteration.class, "AttributeType");
        xStream.omitField(SFEnchantmentInfoCreatureAlteration.class, "EffectType");
        xStream.omitField(SFEnchantmentInfoItemAlteration.class, "AttributeType");
        Annotations.configureAliases(xStream, SFEnchantmentInfoAddEffect.class);
        Annotations.configureAliases(xStream, SFEnchantmentInfoBaneful.class);
        Annotations.configureAliases(xStream, SFEnchantmentInfoCreatureAlteration.class);
        Annotations.configureAliases(xStream, SFEnchantmentInfoItemAlteration.class);
        String string2 = null;
        try {
            string2 = kqo.qF(string);
        }
        catch (Exception exception) {
            throw new haf("Parsing of file '" + string + "' failed.", exception);
        }
        Map map2 = hsj.bvR();
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (hek hek2 : list) {
            int n2;
            hek hek3;
            if (hek2 instanceof SFEnchantmentInfoAddEffect) {
                hek3 = (SFEnchantmentInfoAddEffect)hek2;
                n2 = this.si.getType(hek3.EffectName);
                if (n2 <= 0) {
                    throw new fwd("EffectName '" + hek3.EffectName + "' is invalid.");
                }
                int n3 = this.Xl.getType(hek3.SkillName);
                if (n3 <= 0) {
                    throw new fwd("SkillName '" + hek3.SkillName + "' is invalid.");
                }
                hek3.EffectType = n2;
                hek3.SkillType = n3;
                hek3.EffectName = null;
                hek3.SkillName = null;
            } else if (hek2 instanceof SFEnchantmentInfoBaneful) {
                hek3 = (SFEnchantmentInfoBaneful)hek2;
                ((SFEnchantmentInfoBaneful)hek3).ResourceTypes = new int[((SFEnchantmentInfoBaneful)hek3).ResourceNames.length];
                int n4 = ((SFEnchantmentInfoBaneful)hek3).ResourceNames.length;
                for (n2 = 0; n2 < n4; ++n2) {
                    int n5 = this.ResourceTree.getType(((SFEnchantmentInfoBaneful)hek3).ResourceNames[n2]);
                    if (n5 <= 0) {
                        throw new fwd("ResourceName '" + ((SFEnchantmentInfoBaneful)hek3).ResourceNames[n2] + "' is invalid.");
                    }
                    ((SFEnchantmentInfoBaneful)hek3).ResourceTypes[n2] = n5;
                }
                ((SFEnchantmentInfoBaneful)hek3).ResourceNames = null;
            } else if (hek2 instanceof SFEnchantmentInfoCreatureAlteration) {
                hek3 = (SFEnchantmentInfoCreatureAlteration)hek2;
                n2 = nc.ai(((SFEnchantmentInfoCreatureAlteration)hek3).AttributeName);
                if (n2 <= 0) {
                    throw new fwd("AttributeName '" + ((SFEnchantmentInfoCreatureAlteration)hek3).AttributeName + "' is invalid.");
                }
                bei bei2 = (bei)this.si.hv(((SFEnchantmentInfoCreatureAlteration)hek3).EffectName);
                if (bei2 == null) {
                    throw new fwd("EffectName '" + ((SFEnchantmentInfoCreatureAlteration)hek3).EffectName + "' is invalid.");
                }
                abm[] abmArray = bei2.Kl();
                if (abmArray == null || abmArray.length == 0) {
                    throw new fwd("Effect '" + ((SFEnchantmentInfoCreatureAlteration)hek3).EffectName + "' has no attributealterations.");
                }
                ((SFEnchantmentInfoCreatureAlteration)hek3).AttributeType = n2;
                ((SFEnchantmentInfoCreatureAlteration)hek3).EffectType = bei2.getType();
                ((SFEnchantmentInfoCreatureAlteration)hek3).AttributeName = null;
                ((SFEnchantmentInfoCreatureAlteration)hek3).EffectName = null;
            } else if (hek2 instanceof SFEnchantmentInfoItemAlteration) {
                hek3 = (SFEnchantmentInfoItemAlteration)hek2;
                n2 = nc.ai(((SFEnchantmentInfoItemAlteration)hek3).AttributeName);
                if (n2 <= 0) {
                    throw new fwd("AttributeName '" + ((SFEnchantmentInfoItemAlteration)hek3).AttributeName + "' is invalid.");
                }
                ((SFEnchantmentInfoItemAlteration)hek3).AttributeType = n2;
                ((SFEnchantmentInfoItemAlteration)hek3).AttributeName = null;
            }
            hek2.validate();
            if (map2.containsKey(hek2.Type)) {
                throw new fwd("EnchantmentInfo '" + hek2.Name + "' already exists.");
            }
            map2.put(hek2.Type, hek2);
        }
    }

    public void it(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(SFResourceGroup.class, "ResourceTypes");
        Annotations.configureAliases(xStream, SFResourceGroup.class);
        String string2 = null;
        try {
            string2 = kqo.qF(string);
        }
        catch (Exception exception) {
            throw new haf("Parsing of file '" + string + "' failed.", exception);
        }
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (SFResourceGroup sFResourceGroup : list) {
            sFResourceGroup.ResourceTypes = new int[sFResourceGroup.ResourceNames.length];
            int n2 = sFResourceGroup.ResourceNames.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = this.ResourceTree.getType(sFResourceGroup.ResourceNames[i2]);
                if (n3 <= 0) {
                    throw new fwd("ResourceName '" + sFResourceGroup.ResourceNames[i2] + "' is invalid.");
                }
                sFResourceGroup.ResourceTypes[i2] = n3;
            }
            sFResourceGroup.ResourceNames = null;
            sFResourceGroup.setValidationFlags();
            if (lji.rI(sFResourceGroup.Name)) {
                throw new fwd("ResourceGroup '" + sFResourceGroup.Name + "' already exists.");
            }
            lji.a(sFResourceGroup);
        }
    }

    public void iu(String string) {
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
                    String string3 = "xml-files/server/enchanting/" + string2;
                    this.iw(string3);
                    continue;
                }
                catch (iyg iyg2) {
                    throw new iyg("Parsing of craftingrecipefile " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    public void iv(String string) {
        Object object2;
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(SFEnchantmentInfoAddEffect.class, "EffectType");
        xStream.omitField(SFEnchantmentInfoBaneful.class, "ResourceTypes");
        xStream.omitField(SFEnchantmentInfoCreatureAlteration.class, "AttributeType");
        xStream.omitField(SFEnchantmentInfoItemAlteration.class, "AttributeType");
        Annotations.configureAliases(xStream, SFEnchantmentInfoAddEffect.class);
        Annotations.configureAliases(xStream, SFEnchantmentInfoBaneful.class);
        Annotations.configureAliases(xStream, SFEnchantmentInfoCreatureAlteration.class);
        Annotations.configureAliases(xStream, SFEnchantmentInfoItemAlteration.class);
        Map map2 = hsj.bvR();
        ArrayList arrayList = kvs.cgy();
        for (Object object2 : map2.values()) {
            hek hek2;
            if (object2 instanceof SFEnchantmentInfoAddEffect) {
                hek2 = (SFEnchantmentInfoAddEffect)object2;
                ((SFEnchantmentInfoAddEffect)hek2).EffectName = ((SFEnchantmentInfoAddEffect)hek2).getEffectName();
            } else if (object2 instanceof SFEnchantmentInfoBaneful) {
                hek2 = (SFEnchantmentInfoBaneful)object2;
                ((SFEnchantmentInfoBaneful)hek2).ResourceNames = new String[((SFEnchantmentInfoBaneful)hek2).ResourceTypes.length];
                int n2 = ((SFEnchantmentInfoBaneful)hek2).ResourceNames.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    ((SFEnchantmentInfoBaneful)hek2).ResourceNames[i2] = this.ResourceTree.getName(((SFEnchantmentInfoBaneful)hek2).ResourceTypes[i2]);
                }
            } else if (object2 instanceof SFEnchantmentInfoCreatureAlteration) {
                hek2 = (SFEnchantmentInfoCreatureAlteration)object2;
                ((SFEnchantmentInfoCreatureAlteration)hek2).AttributeName = ((SFEnchantmentInfoCreatureAlteration)hek2).getAttributeName();
            } else if (object2 instanceof SFEnchantmentInfoItemAlteration) {
                hek2 = (SFEnchantmentInfoItemAlteration)object2;
                ((SFEnchantmentInfoItemAlteration)hek2).AttributeName = ((SFEnchantmentInfoItemAlteration)hek2).getAttributeName();
            }
            arrayList.add(object2);
        }
        String string2 = xStream.toXML(arrayList);
        object2 = jqv.pM(string2);
        gbw.b((Document)object2, new jtz(string));
    }

    private void iw(String string) {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.omitField(kop.class, "Ingredients");
        xStream.omitField(kop.class, "RareIngredient");
        xStream.omitField(SFRecipeEnchantment.class, "EnchantmentType");
        xStream.omitField(SFRecipeTransmutation.class, "TargetResourceType");
        Annotations.configureAliases(xStream, SFRecipeEnchantment.class);
        Annotations.configureAliases(xStream, SFRecipeTransmutation.class);
        String string2 = null;
        try {
            string2 = kqo.qF(string);
        }
        catch (Exception exception) {
            throw new haf("Parsing of file '" + string + "' failed.", exception);
        }
        Map map2 = hsj.bvP();
        Map map3 = hsj.bvQ();
        Map map4 = hsj.bvS();
        Object object = xStream.fromXML(string2);
        List list = (List)object;
        for (kop kop2 : list) {
            int n2;
            Object object2;
            Object object3;
            if (kop2 instanceof SFRecipeEnchantment) {
                object3 = (SFRecipeEnchantment)kop2;
                object2 = hsj.mD(((SFRecipeEnchantment)object3).EnchantmentName);
                if (object2 == null) {
                    throw new fwd("EnchantmentName '" + ((SFRecipeEnchantment)object3).EnchantmentName + "' is invalid.");
                }
                ((SFRecipeEnchantment)object3).EnchantmentType = ((hek)object2).Type;
                ((SFRecipeEnchantment)object3).EnchantmentName = null;
            } else if (kop2 instanceof SFRecipeTransmutation) {
                object3 = (SFRecipeTransmutation)kop2;
                ((SFRecipeTransmutation)object3).TargetResourceType = this.ResourceTree.getType(((SFRecipeTransmutation)object3).TargetResourceName);
                if (((SFRecipeTransmutation)object3).TargetResourceType <= 0) {
                    throw new fwd("TargetResourceName '" + ((SFRecipeTransmutation)object3).TargetResourceName + "' is invalid.");
                }
                ((SFRecipeTransmutation)object3).TargetResourceName = null;
            }
            kop2.RareIngredient = new hou();
            kop2.RareIngredient.ResourceType = this.ResourceTree.getType(kop2.RareIngredientResourceName);
            if (kop2.RareIngredient.ResourceType <= 0) {
                throw new fwd("RareIngredientResourceName '" + kop2.RareIngredientResourceName + "' is invalid.");
            }
            kop2.RareIngredient.jW = 1;
            kop2.Ingredients = new hou[kop2.IngredientResourceNames.length];
            int n3 = kop2.Ingredients.length;
            for (n2 = 0; n2 < n3; ++n2) {
                kop2.Ingredients[n2] = new hou();
                kop2.Ingredients[n2].ResourceType = this.ResourceTree.getType(kop2.IngredientResourceNames[n2]);
                if (kop2.Ingredients[n2].ResourceType <= 0) {
                    throw new fwd("IngredientResourceName '" + kop2.IngredientResourceNames[n2] + "' is invalid.");
                }
                kop2.Ingredients[n2].jW = 5;
            }
            kop2.IngredientResourceTypes = new int[4];
            kop2.IngredientResourceTypes[0] = kop2.RareIngredient.ResourceType;
            n3 = kop2.Ingredients.length;
            for (n2 = 0; n2 < n3; ++n2) {
                kop2.IngredientResourceTypes[n2 + 1] = kop2.Ingredients[n2].ResourceType;
            }
            object3 = lji.rJ(kop2.ResourceGroupName);
            if (object3 == null) {
                throw new fwd("ResourceGroupName '" + kop2.ResourceGroupName + "' is invalid.");
            }
            kop2.IngredientResourceNames = null;
            kop2.RareIngredientResourceName = null;
            kop2.validate();
            if (kop2 instanceof SFRecipeEnchantment) {
                object2 = (SFRecipeEnchantment)kop2;
                hek hek2 = ((SFRecipeEnchantment)object2).getEnchantmentInfo();
                if (((SFResourceGroup)object3).NeedsPrefixEnchantmentName && hek2.PrefixName == null) {
                    throw new iyg("Recipe '" + kop2.Name + "' has targetgroup that needs prefixname but enchantmentinfo has null prefixname.");
                }
                if (((SFResourceGroup)object3).NeedsPostfixEnchantmentName && hek2.PostfixName == null) {
                    throw new iyg("Recipe '" + kop2.Name + "' has targetgroup that needs postfixname but enchantmentinfo has null postfixname.");
                }
                if (map2.containsKey(kop2.Type)) {
                    throw new fwd("RecipeEnchantment '" + kop2.Name + "' already exists.");
                }
                map2.put(kop2.Type, (SFRecipeEnchantment)kop2);
                continue;
            }
            if (map3.containsKey(kop2.Type)) {
                throw new fwd("RecipeTransmutation '" + kop2.Name + "' already exists.");
            }
            object2 = (SFRecipeTransmutation)kop2;
            map3.put(kop2.Type, object2);
            map4.put(((SFRecipeTransmutation)object2).TargetResourceType, ((SFRecipeTransmutation)object2).Type);
        }
    }
}

