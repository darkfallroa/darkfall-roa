// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class drp
extends drn {
    public SFGUID odg = null;
    public SFGUID yzw = null;
    public SFGUID gpb = null;
    public int ork = -1;
    public int yzx = -1;
    public float yzy = 0.0f;
    public dse[] yzz = null;

    public drp() {
        super(14);
    }

    public String jnc() {
        return SFGamelogicInfo.sby().dww(this.yzx);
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
        stringBuilder.append(" NewWeaponResourceType='");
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
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.odg == null) {
            nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() InventoryGUID is null.");
            return false;
        }
        if (this.gpb == null) {
            nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() ContainerItemGUID is null.");
            return false;
        }
        if (this.ork < 0) {
            nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() SlotNumber is invalid.");
            return false;
        }
        if (!SFResourceConstants.buf(this.yzx)) {
            nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() NewWeaponResourceType is invalid.");
            return false;
        }
        if (this.yzy <= 0.0f) {
            nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() WeaponCost is invalid.");
            return false;
        }
        if (this.yzz == null || this.yzz.length == 0) {
            nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() CurrencyItems array is null or empty.");
            return false;
        }
        int n = this.yzz.length;
        for (int i = 0; i < n; ++i) {
            if (this.yzz[i] == null) {
                nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() CurrencyItem " + i + " in array is null.");
                return false;
            }
            if (this.yzz[i].dwj()) continue;
            nhv.aav(5, "SFTransactionInfoAddStartingWeapon", "validate() CurrencyItem " + i + " in array is invalid.");
            return false;
        }
        return true;
    }
}

