// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;

public class imm {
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
    public jgj[] iXp = null;
    public List iXq = null;
    private static dux ResourceTree = hsj.bvJ();
    private static dux Xl = hsj.bvK();
    private int iXr = 0;

    public void jZ(SFGUID sFGUID) {
        assert (!this.iXq.contains(sFGUID));
        this.iXq.add(sFGUID);
    }

    public boolean bGd() {
        assert (this.Mb != null);
        assert (this.ahJ > 0);
        assert (this.fmA > 0);
        if (this.iXk < 0.0f) {
            return false;
        }
        return !(this.bGl() ? this.iXg < 0.0f : Xl.isDescendant(this.fmA, arc.aRY) && !ResourceTree.isDescendant(this.ahJ, lft.kZk) && this.iXh < 0.0f);
    }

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

    public kpw bGe() {
        kpw kpw2 = new kpw();
        kpw2.Mb = this.Mb;
        kpw2.ahJ = this.ahJ;
        kpw2.fmA = this.fmA;
        kpw2.iXf = this.iXf;
        kpw2.ghT = this.ghT;
        kpw2.iXg = this.iXg;
        kpw2.iXh = this.iXh;
        kpw2.iXi = this.iXi;
        kpw2.ghU = this.ghU;
        kpw2.exq = this.exq;
        kpw2.iXj = this.iXj;
        kpw2.iXk = this.iXk;
        kpw2.iXl = this.iXl;
        kpw2.ResourceTypes = this.ResourceTypes;
        kpw2.iXm = this.iXm;
        kpw2.iXn = this.iXn;
        kpw2.iXo = this.iXo;
        kpw2.iXp = this.iXp;
        return kpw2;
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

    public SFInventoryConstants$WeaponTypes bGi() {
        if (this.iXr <= 0) {
            dkh.c(5, "SFWeaponInfo", "getPreviousWeaponType() PreviousItemResourceType is invalid.");
            return null;
        }
        return SFInventoryConstants$WeaponTypes.getWeaponType(this.iXr);
    }

    public final boolean bGj() {
        if (this.ahJ <= 0) {
            return false;
        }
        return lft.Kg(this.ahJ);
    }

    public final boolean bGk() {
        if (this.ahJ <= 0) {
            return false;
        }
        return ResourceTree.isDescendant(this.ahJ, lft.kZm);
    }

    public final boolean bGl() {
        if (this.fmA <= 0) {
            return false;
        }
        return hsj.bvK().isDescendant(this.fmA, arc.aRQ) || hsj.bvK().isDescendant(this.fmA, arc.aRS);
    }

    public final boolean EU() {
        if (this.ahJ <= 0) {
            return false;
        }
        return ResourceTree.isDescendant(this.ahJ, lft.kZn);
    }

    public final boolean bGm() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.bGh();
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "SFWeaponInfo", "isNaturalWeapon() WeaponType is null.");
            return false;
        }
        return SFInventoryConstants$WeaponTypes.isNaturalWeapon(sFInventoryConstants$WeaponTypes);
    }

    public final boolean bGn() {
        if (this.ahJ <= 0) {
            return false;
        }
        return ResourceTree.isDescendant(this.ahJ, lft.lcr);
    }

    public boolean bGo() {
        return this.fmA > 0;
    }

    public void reset() {
        this.Mb = null;
        this.iXr = this.ahJ;
        this.ahJ = 0;
        this.fmA = 0;
        this.iXf = 0;
        this.ghT = 0.0f;
        this.iXg = 0.0f;
        this.iXh = 0.0f;
        this.iXi = 0.0f;
        this.ghU = 0.0f;
        this.exq = 0.0f;
        this.iXj = 0.0f;
        this.iXk = 0.0f;
        this.iXl = 0.0f;
        this.ResourceTypes = null;
        this.iXn = 0.0f;
        this.iXm = 0.0f;
        this.iXo = 0.0f;
        this.iXp = null;
        if (this.iXq != null && !this.iXq.isEmpty()) {
            dkh.c(5, "SFWeaponInfo", "reset() SkillExtensionEffectGUIDs list is not empty.");
            assert (false);
            this.iXq.clear();
        }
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

