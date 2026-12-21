// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class doi {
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
    public dnf[] xus = null;
    public List xut = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private static SFListItemTree kps = SFGamelogicInfo.sbz();
    private int xuu = 0;

    public void bbx(SFGUID sFGUID) {
        assert (!this.xut.contains(sFGUID));
        this.xut.add(sFGUID);
    }

    public boolean jbo() {
        assert (this.ili != null);
        assert (this.gdu > 0);
        assert (this.wyn > 0);
        if (this.xun < 0.0f) {
            return false;
        }
        return !(this.jbv() ? this.xuj < 0.0f : kps.adz(this.wyn, SFSkillConstants.wax) && !ResourceTree.adz(this.gdu, SFResourceConstants.ugj) && this.xuk < 0.0f);
    }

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

    public doj jbp() {
        doj doj2 = new doj();
        doj2.ili = this.ili;
        doj2.gdu = this.gdu;
        doj2.wyn = this.wyn;
        doj2.xui = this.xui;
        doj2.vkq = this.vkq;
        doj2.xuj = this.xuj;
        doj2.xuk = this.xuk;
        doj2.xul = this.xul;
        doj2.vkr = this.vkr;
        doj2.ikd = this.ikd;
        doj2.xum = this.xum;
        doj2.xun = this.xun;
        doj2.xuo = this.xuo;
        doj2.ResourceTypes = this.ResourceTypes;
        doj2.xup = this.xup;
        doj2.xuq = this.xuq;
        doj2.xur = this.xur;
        doj2.xus = this.xus;
        return doj2;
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

    public SFInventoryConstants$WeaponTypes jbs() {
        if (this.xuu <= 0) {
            nhv.aav(5, "SFWeaponInfo", "getPreviousWeaponType() PreviousItemResourceType is invalid.");
            return null;
        }
        return SFInventoryConstants$WeaponTypes.getWeaponType(this.xuu);
    }

    public final boolean jbt() {
        if (this.gdu <= 0) {
            return false;
        }
        return SFResourceConstants.buf(this.gdu);
    }

    public final boolean jbu() {
        if (this.gdu <= 0) {
            return false;
        }
        return ResourceTree.adz(this.gdu, SFResourceConstants.ugn);
    }

    public final boolean jbv() {
        if (this.wyn <= 0) {
            return false;
        }
        return SFGamelogicInfo.sbz().adz(this.wyn, SFSkillConstants.wap) || SFGamelogicInfo.sbz().adz(this.wyn, SFSkillConstants.war);
    }

    public final boolean jbw() {
        if (this.gdu <= 0) {
            return false;
        }
        return ResourceTree.adz(this.gdu, SFResourceConstants.ugo);
    }

    public final boolean jbx() {
        if (this.gdu <= 0) {
            return false;
        }
        return ResourceTree.adz(this.gdu, SFResourceConstants.uge);
    }

    public final boolean jby() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.jbr();
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "SFWeaponInfo", "isNaturalWeapon() WeaponType is null.");
            return false;
        }
        return SFInventoryConstants$WeaponTypes.isNaturalWeapon(sFInventoryConstants$WeaponTypes);
    }

    public final boolean jbz() {
        if (this.gdu <= 0) {
            return false;
        }
        return ResourceTree.adz(this.gdu, SFResourceConstants.urk);
    }

    public boolean jca() {
        return this.wyn > 0;
    }

    public void reset() {
        this.ili = null;
        this.xuu = this.gdu;
        this.gdu = 0;
        this.wyn = 0;
        this.xui = 0;
        this.vkq = 0.0f;
        this.xuj = 0.0f;
        this.xuk = 0.0f;
        this.xul = 0.0f;
        this.vkr = 0.0f;
        this.ikd = 0.0f;
        this.xum = 0.0f;
        this.xun = 0.0f;
        this.xuo = 0.0f;
        this.ResourceTypes = null;
        this.xuq = 0.0f;
        this.xup = 0.0f;
        this.xur = 0.0f;
        this.xus = null;
        if (this.xut != null && !this.xut.isEmpty()) {
            nhv.aav(5, "SFWeaponInfo", "reset() SkillExtensionEffectGUIDs list is not empty.");
            assert (false);
            this.xut.clear();
        }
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

