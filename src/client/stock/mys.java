// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class mys
extends DefaultMutableTreeNode
implements Comparable {
    public static final int boct = 1;
    public static final int bocu = 2;
    public static final int bocv = 3;
    public static final int bocw = 4;
    public static final int bocx = 5;
    public static final int bocy = 6;
    public static final int bocz = 7;
    public static final int boda = 8;
    public static final int bodb = 9;
    public static final int bodc = 10;
    public static final int bodd = 11;
    public static final int bode = 12;
    public static final int bodf = 13;
    public static final int bodg = 14;
    public static final int bodh = 15;
    public static final int bodi = 16;
    public static final int bodj = 17;
    public static final int bodk = 18;
    public static final int bodl = 19;
    public static final int bodm = 20;
    public static final int bodn = 21;
    public static final int bodo = 22;
    public static boolean bnwf = false;
    private int aja = -1;
    private int Type = -1;
    private String Name = null;
    private Object bodp = null;

    public mys(int n, int n2, String string) {
        this.aja = n;
        this.Type = n2;
        this.Name = string;
    }

    public mys(int n, Object object) {
        this(n, -1, null, object);
    }

    public mys(int n, int n2, String string, Object object) {
        this.aja = n;
        this.Type = n2;
        this.Name = string;
        if (this.Name == null) {
            switch (this.aja) {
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
        this.bodp = object;
    }

    public int aca() {
        return this.aja;
    }

    public void aah(int n) {
        this.aja = n;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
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

    public Object anl() {
        return this.bodp;
    }

    public void aae(Object object) {
        this.bodp = object;
    }

    @Override
    public String toString() {
        if (this.bodp != null) {
            switch (this.aja) {
                case 2: {
                    return "AttachedMesh: '" + ((cox)this.bodp).grp() + "'   '" + ((cox)this.bodp).gqn() + "'";
                }
                case 3: {
                    return "DummyMesh: '" + ((cpd)this.bodp).grp() + "'";
                }
                case 5: {
                    String string = ((azq)this.bodp).chq();
                    return "EnchantmentConfiguration: '" + string.substring(17, string.length()) + "'";
                }
                case 7: {
                    return "Ingredient: '" + ((ddz)this.bodp).ifu() + "'";
                }
                case 8: {
                    return "MaterialShaderPair: MaterialID=" + ((cpj)this.bodp).gra();
                }
                case 10: {
                    return "PaperDollItem: '" + this.Name + "'";
                }
                case 11: {
                    return "PaperDollItemNPC: '" + this.Name + "'";
                }
                case 12: {
                    return "Crafting: '" + ((deh)this.bodp).igd() + "'";
                }
                case 13: {
                    return "Enchanting: " + ((dei)this.bodp).getEnchantmentName();
                }
                case 14: {
                    return "RequiredSkill: " + ((dek)this.bodp).igg();
                }
                case 19: {
                    return SFSpecialEffectConstants.cch(this.Type);
                }
                case 20: {
                    return "Group:  " + this.Name;
                }
                case 21: {
                    return ((SFSpecialEffect)this.bodp).getEffectClassName() + "  (Sub)";
                }
                case 22: {
                    return "SubsetMesh: '" + ((cqb)this.bodp).grp() + "'   '" + ((cqb)this.bodp).guc() + "'";
                }
            }
            return this.bodp.toString();
        }
        return this.Name;
    }

    public ngx rwi() {
        switch (this.aja) {
            case 1: {
                return SFGamelogicInfo.sbu().dxj(this.Type);
            }
            case 4: {
                return SFGamelogicInfo.sbv().dxj(this.Type);
            }
            case 6: {
                return SFGamelogicInfo.sbw().dxj(this.Type);
            }
            case 15: {
                return SFGamelogicInfo.sby().dxj(this.Type);
            }
            case 17: {
                return SFGamelogicInfo.sbz().dxj(this.Type);
            }
        }
        return null;
    }

    public SFListItemTree rwj() {
        switch (this.aja) {
            case 1: {
                return SFGamelogicInfo.sbu();
            }
            case 4: {
                return SFGamelogicInfo.sbv();
            }
            case 6: {
                return SFGamelogicInfo.sbw();
            }
            case 15: {
                return SFGamelogicInfo.sby();
            }
            case 17: {
                return SFGamelogicInfo.sbz();
            }
        }
        return null;
    }

    public String rwk() {
        ngx ngx2 = this.rwi();
        if (ngx2 != null) {
            return this.aac(ngx2);
        }
        if (this.bodp != null) {
            return this.bodp.toString();
        }
        return null;
    }

    private String aac(ngx ngx2) {
        Class<?> clazz = ngx2.getClass();
        Field[] fieldArray = clazz.getDeclaredFields();
        StringBuilder stringBuilder = new StringBuilder("<html>");
        Object object = null;
        for (int i = 0; i < fieldArray.length; ++i) {
            fieldArray[i].setAccessible(true);
            if (fieldArray[i].getModifiers() == 1 || fieldArray[i].getModifiers() == 16) continue;
            try {
                object = fieldArray[i].get(ngx2);
            }
            catch (Exception exception) {
                nhv.aav(0, "SFXMLNode", "createToolTip() Exception: " + String.valueOf(exception));
                object = "??";
            }
            stringBuilder.append(fieldArray[i].getName());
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
        if (object instanceof mys) {
            mys mys2 = (mys)object;
            if (this.aja != mys2.aca()) {
                if (bnwf) {
                    return mys2.aca() - this.aja;
                }
                return this.aja - mys2.aca();
            }
            if (this.aja == 19) {
                // empty if block
            }
            return this.getName().toLowerCase().compareTo(mys2.getName().toLowerCase());
        }
        nhv.aav(5, "SFXMLNode", "compareTo() Object is not a SFXMLNode! It's a " + object.getClass().getName());
        assert (false);
        return -1;
    }
}

