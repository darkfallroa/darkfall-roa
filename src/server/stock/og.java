// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;

public class og
extends DefaultMutableTreeNode
implements Comparable {
    public static final int ACTION = 1;
    public static final int Jq = 2;
    public static final int Jr = 3;
    public static final int zA = 4;
    public static final int Js = 5;
    public static final int FUNCTION = 6;
    public static final int Jt = 7;
    public static final int Ju = 8;
    public static final int Jv = 9;
    public static final int Jw = 10;
    public static final int Jx = 11;
    public static final int Jy = 12;
    public static final int Jz = 13;
    public static final int JA = 14;
    public static final int JB = 15;
    public static final int ROOT = 16;
    public static final int JC = 17;
    public static final int JD = 18;
    public static final int JE = 19;
    public static final int JF = 20;
    public static final int JG = 21;
    public static final int JH = 22;
    public static boolean JI = false;
    private int HH = -1;
    private int Type = -1;
    private String Name = null;
    private Object JJ = null;

    public og(int n2, int n3, String string) {
        this.HH = n2;
        this.Type = n3;
        this.Name = string;
    }

    public og(int n2, Object object) {
        this(n2, -1, null, object);
    }

    public og(int n2, int n3, String string, Object object) {
        this.HH = n2;
        this.Type = n3;
        this.Name = string;
        if (this.Name == null) {
            switch (this.HH) {
                case 2: {
                    this.Name = "AttachedMesh";
                    break;
                }
                case 3: {
                    this.Name = "DummyMesh";
                    break;
                }
                case 8: {
                    this.Name = "MaterialShaderPair";
                    break;
                }
                case 22: {
                    this.Name = "SubsetMesh";
                    break;
                }
                default: {
                    this.Name = "Unknown nodetype";
                }
            }
        }
        this.JJ = object;
    }

    public int getNodeType() {
        return this.HH;
    }

    public void bB(int n2) {
        this.HH = n2;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public String getName() {
        if (this.Name == null) {
            return this.toString();
        }
        if (this.Name.endsWith(" *")) {
            return this.Name.substring(0, this.Name.length() - 2);
        }
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public Object getValue() {
        return this.JJ;
    }

    public void setValue(Object object) {
        this.JJ = object;
    }

    @Override
    public String toString() {
        if (this.JJ != null) {
            switch (this.HH) {
                case 2: {
                    return "AttachedMesh: '" + ((gxi)this.JJ).bQn() + "'   '" + ((gxi)this.JJ).getFileName() + "'";
                }
                case 3: {
                    return "DummyMesh: '" + ((hdh)this.JJ).bQn() + "'";
                }
                case 5: {
                    String string = ((atq)this.JJ).Ea();
                    return "EnchantmentConfiguration: '" + string.substring(17, string.length()) + "'";
                }
                case 7: {
                    return "Ingredient: '" + ((hou)this.JJ).getResourceName() + "'";
                }
                case 8: {
                    return "MaterialShaderPair: MaterialID=" + ((sd)this.JJ).aQ();
                }
                case 10: {
                    return "PaperDollItem: '" + this.Name + "'";
                }
                case 11: {
                    return "PaperDollItemNPC: '" + this.Name + "'";
                }
                case 12: {
                    return "Crafting: '" + ((aax)this.JJ).getResourceName() + "'";
                }
                case 13: {
                    return "Enchanting: " + ((fnj)this.JJ).getEnchantmentName();
                }
                case 14: {
                    return "RequiredSkill: " + ((jhw)this.JJ).getSkillName();
                }
                case 19: {
                    return lut.N(this.Type);
                }
                case 20: {
                    return "Group:  " + this.Name;
                }
                case 21: {
                    return ((SFSpecialEffect)this.JJ).getEffectClassName() + "  (Sub)";
                }
                case 22: {
                    return "SubsetMesh: '" + ((cca)this.JJ).bQn() + "'   '" + ((cca)this.JJ).getFileName() + "'";
                }
            }
            return this.JJ.toString();
        }
        return this.Name;
    }

    public fcv lj() {
        switch (this.HH) {
            case 1: {
                return hsj.bvF().pi(this.Type);
            }
            case 4: {
                return hsj.bvG().pi(this.Type);
            }
            case 6: {
                return hsj.bvH().pi(this.Type);
            }
            case 15: {
                return hsj.bvJ().pi(this.Type);
            }
            case 17: {
                return hsj.bvK().pi(this.Type);
            }
        }
        return null;
    }

    public dux lk() {
        switch (this.HH) {
            case 1: {
                return hsj.bvF();
            }
            case 4: {
                return hsj.bvG();
            }
            case 6: {
                return hsj.bvH();
            }
            case 15: {
                return hsj.bvJ();
            }
            case 17: {
                return hsj.bvK();
            }
        }
        return null;
    }

    public String getToolTipText() {
        fcv fcv2 = this.lj();
        if (fcv2 != null) {
            return this.a(fcv2);
        }
        if (this.JJ != null) {
            return this.JJ.toString();
        }
        return null;
    }

    private String a(fcv fcv2) {
        Class<?> clazz = fcv2.getClass();
        Field[] fieldArray = clazz.getDeclaredFields();
        StringBuilder stringBuilder = new StringBuilder("<html>");
        Object object = null;
        for (int i2 = 0; i2 < fieldArray.length; ++i2) {
            fieldArray[i2].setAccessible(true);
            if (fieldArray[i2].getModifiers() == 1 || fieldArray[i2].getModifiers() == 16) continue;
            try {
                object = fieldArray[i2].get(fcv2);
            }
            catch (Exception exception) {
                dkh.c(0, "SFXMLNode", "createToolTip() Exception: " + exception);
                object = "??";
            }
            stringBuilder.append(fieldArray[i2].getName());
            stringBuilder.append("=");
            if (object != null) {
                stringBuilder.append(object.toString());
            } else {
                stringBuilder.append("null");
            }
            stringBuilder.append("<br>");
        }
        stringBuilder.append("</html>");
        return stringBuilder.toString();
    }

    public int compareTo(Object object) {
        if (object instanceof og) {
            og og2 = (og)object;
            if (this.HH != og2.getNodeType()) {
                if (JI) {
                    return og2.getNodeType() - this.HH;
                }
                return this.HH - og2.getNodeType();
            }
            if (this.HH == 19) {
                // empty if block
            }
            return this.getName().toLowerCase().compareTo(og2.getName().toLowerCase());
        }
        dkh.c(5, "SFXMLNode", "compareTo() Object is not a SFXMLNode! It's a " + object.getClass().getName());
        assert (false);
        return -1;
    }
}

