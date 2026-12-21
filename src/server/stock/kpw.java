// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;

public class kpw {
    public SFGUID Mb = null;
    public int ahJ = 0;
    public int fmA = 0;
    public int iXf = 0;
    public float ghT = 0.0f;
    public float iXg = 0.0f;
    public float iXh = 0.0f;
    public float iXi = 0.0f;
    public float ghU = 0.0f;
    public float exq = 0.0f;
    public float iXj = 0.0f;
    public float iXk = 0.0f;
    public float iXl = 0.0f;
    public int[] ResourceTypes = null;
    public float iXm = 0.0f;
    public float iXn = 0.0f;
    public float iXo = 0.0f;
    public cgm kGv = null;
    public jgj[] iXp = null;
    private static dux ResourceTree = hsj.bvJ();
    private static dux Xl = hsj.bvK();

    public boolean d(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (this.iXp == null) {
            return false;
        }
        int n2 = this.iXp.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.iXp[i2].fmD != sFSkillExtension$ExtensionType) continue;
            return true;
        }
        return false;
    }

    public float HI(int n2) {
        if (this.ResourceTypes == null) {
            return 0.0f;
        }
        boolean bl2 = false;
        int n3 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(n2, this.ResourceTypes[i2])) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return 0.0f;
        }
        float f2 = 0.0f;
        if (this.iXm > 0.0f) {
            f2 += this.iXm;
        }
        if (this.iXn > 0.0f) {
            f2 += this.iXn;
        }
        return f2;
    }

    public String bGf() {
        if (this.ahJ <= 0) {
            return "NULL";
        }
        return ResourceTree.getName(this.ahJ);
    }

    public float D(int n2) {
        switch (n2) {
            case 624: {
                return this.iXg;
            }
            case 640: {
                return this.iXh;
            }
            case 656: {
                return this.iXi;
            }
            case 704: {
                return this.ghU;
            }
            case 672: {
                return this.exq;
            }
            case 688: {
                return this.iXj;
            }
            case 1104: {
                return this.iXk;
            }
            case 5824: {
                return this.iXl;
            }
        }
        dkh.c(5, "SFWeaponInfo", "getPropertyValue() PropertyType is invalid: " + n2);
        assert (false);
        return 0.0f;
    }

    public String bGg() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.bGh();
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "SFWeaponInfo", "getWeaponName() WeaponType is invalid.");
            return null;
        }
        return sFInventoryConstants$WeaponTypes.name();
    }

    public String aCQ() {
        if (this.fmA <= 0) {
            return "NULL";
        }
        return Xl.getName(this.fmA);
    }

    public SFInventoryConstants$WeaponTypes bGh() {
        if (this.ahJ <= 0) {
            dkh.c(5, "SFWeaponInfo", "getWeaponType() ItemResourceType is invalid.");
            return null;
        }
        return SFInventoryConstants$WeaponTypes.getWeaponType(this.ahJ);
    }

    public final boolean bGj() {
        if (this.ahJ <= 0) {
            return false;
        }
        return lft.Kg(this.ahJ);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWeaponInfo: ItemGUID=");
        stringBuilder.append(this.Mb);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.bGf());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

