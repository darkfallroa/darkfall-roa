// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class drs
extends drn {
    public SFGUID yzw = null;
    public SFGUID odg = null;
    public SFGUID gpb = null;
    public int ork = -1;
    public int zah = -1;
    public int yzx = -1;
    public float yzy = 0.0f;
    public dse[] yzz = null;
    public dsd zai = null;

    public drs() {
        super(15);
    }

    public String jnc() {
        return SFGamelogicInfo.sby().dww(this.yzx);
    }

    public String jnd() {
        return SFGamelogicInfo.sby().dww(this.zah);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" InventoryGUID=");
        stringBuilder.append(this.odg);
        stringBuilder.append(" ContainerItemGUID=");
        stringBuilder.append(this.gpb);
        stringBuilder.append(" SlotNumber=");
        stringBuilder.append(this.ork);
        stringBuilder.append(" OldWeaponResourceType='");
        stringBuilder.append(this.jnd());
        stringBuilder.append("' NewWeaponResourceType='");
        stringBuilder.append(this.jnc());
        stringBuilder.append("' WeaponCost=");
        stringBuilder.append(this.yzy);
        stringBuilder.append(" CurrencyItems=[");
        int n = this.yzz.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.yzz[i]);
        }
        stringBuilder.append("] OldWeaponItem=");
        stringBuilder.append(this.zai);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.odg == null) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.gpb == null) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.ork < 0) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() SlotNumber is invalid.");
            return false;
        }
        if (!SFResourceConstants.buf(this.zah)) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() OldWeaponResourceType is invalid.");
            return false;
        }
        if (!SFResourceConstants.buf(this.yzx)) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() NewWeaponResourceType is invalid.");
            return false;
        }
        if (this.yzy <= 0.0f) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() WeaponCost is invalid.");
            return false;
        }
        if (this.yzz == null || this.yzz.length == 0) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() CurrencyItems array is null or empty.");
            return false;
        }
        if (this.zai == null) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() OldWeaponItem is null.");
            return false;
        }
        if (!this.zai.dwj()) {
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() OldWeaponItem is invalid.");
            return false;
        }
        int n = this.yzz.length;
        for (int i = 0; i < n; ++i) {
            if (this.yzz[i] == null) {
                nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() CurrencyItem " + i + " in array is null.");
                return false;
            }
            if (this.yzz[i].dwj()) continue;
            nhv.aav(5, "SFTransactionInfoChangeStartingWeapon", "validate() CurrencyItem " + i + " in array is invalid.");
            return false;
        }
        return true;
    }
}

