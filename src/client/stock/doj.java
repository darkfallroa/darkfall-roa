// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class doj {
    public SFGUID ili = null;
    public int gdu = 0;
    public int wyn = 0;
    public int xui = 0;
    public float vkq = 0.0f;
    public float xuj = 0.0f;
    public float xuk = 0.0f;
    public float xul = 0.0f;
    public float vkr = 0.0f;
    public float ikd = 0.0f;
    public float xum = 0.0f;
    public float xun = 0.0f;
    public float xuo = 0.0f;
    public int[] ResourceTypes = null;
    public float xup = 0.0f;
    public float xuq = 0.0f;
    public float xur = 0.0f;
    public dis xuw = null;
    public dnf[] xus = null;
    public dyh xux = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public boolean aad(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (this.xus == null) {
            return false;
        }
        int n = this.xus.length;
        for (int i = 0; i < n; ++i) {
            if (this.xus[i].xrc != sFSkillExtension$ExtensionType) continue;
            return true;
        }
        return false;
    }

    public float cbt(int n) {
        if (this.ResourceTypes == null) {
            return 0.0f;
        }
        boolean bl = false;
        int n2 = this.ResourceTypes.length;
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(n, this.ResourceTypes[i])) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return 0.0f;
        }
        float f = 0.0f;
        if (this.xup > 0.0f) {
            f += this.xup;
        }
        if (this.xuq > 0.0f) {
            f += this.xuq;
        }
        return f;
    }

    public String izc() {
        if (this.gdu <= 0) {
            return "NULL";
        }
        return ResourceTree.dww(this.gdu);
    }

    public float bwk(int n) {
        switch (n) {
            case 624: {
                return this.xuj;
            }
            case 640: {
                return this.xuk;
            }
            case 656: {
                return this.xul;
            }
            case 704: {
                return this.vkr;
            }
            case 672: {
                return this.ikd;
            }
            case 688: {
                return this.xum;
            }
            case 1104: {
                return this.xun;
            }
            case 5824: {
                return this.xuo;
            }
        }
        nhv.aav(5, "SFWeaponInfo", "getPropertyValue() PropertyType is invalid: " + n);
        assert (false);
        return 0.0f;
    }

    public String jbq() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.jbr();
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "SFWeaponInfo", "getWeaponName() WeaponType is invalid.");
            return null;
        }
        return sFInventoryConstants$WeaponTypes.name();
    }

    public String iqu() {
        if (this.wyn <= 0) {
            return "NULL";
        }
        return kps.dww(this.wyn);
    }

    public SFInventoryConstants$WeaponTypes jbr() {
        if (this.gdu <= 0) {
            nhv.aav(5, "SFWeaponInfo", "getWeaponType() ItemResourceType is invalid.");
            return null;
        }
        return SFInventoryConstants$WeaponTypes.getWeaponType(this.gdu);
    }

    public final boolean jcb() {
        if (this.gdu <= 0) {
            return false;
        }
        return SFResourceConstants.buf(this.gdu);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWeaponInfo: ItemGUID=");
        stringBuilder.append(this.ili);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.izc());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

