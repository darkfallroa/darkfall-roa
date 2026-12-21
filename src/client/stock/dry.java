// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dry
extends drn {
    private static final String zaz = "SFTransactionInfoSplitAndDropOnGround";
    public SFGUID zaj = null;
    public SFGUID zak = null;
    public dsh zat = null;
    public SFGUID zam = null;
    public SFGUID zan = null;
    public SFGUID zau = null;
    public SFGUID zba = null;
    public dsd zax = null;

    public dry() {
        super(16);
    }

    @Override
    public String jmz() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.jmz());
        stringBuilder.append(" ObjectAInventoryGUID=");
        stringBuilder.append(this.zaj);
        stringBuilder.append(" ObjectAContainerItemGUID=");
        stringBuilder.append(this.zak);
        stringBuilder.append(" ObjectAItem=");
        stringBuilder.append(this.zat);
        stringBuilder.append(" ObjectBInventoryGUID=");
        stringBuilder.append(this.zam);
        stringBuilder.append(" ObjectBContainerItemGUID=");
        stringBuilder.append(this.zan);
        stringBuilder.append(" ObjectBItemGUID=");
        stringBuilder.append(this.zau);
        stringBuilder.append(" RequestingInventoryServerGUID=");
        stringBuilder.append(this.zba);
        return stringBuilder.toString();
    }

    @Override
    public boolean dwj() {
        if (!super.dwj()) {
            return false;
        }
        if (this.zba == null) {
            nhv.acz(zaz, "validate() RequestingInventoryServerGUID is null");
            return false;
        }
        if (this.zaj == null) {
            nhv.aav(5, zaz, "validate() ObjectAInventoryGUID is null.");
            return false;
        }
        if (this.zak == null) {
            nhv.aav(5, zaz, "validate() ObjectAContainerItemGUID is null.");
            return false;
        }
        if (this.zat == null) {
            nhv.aav(5, zaz, "validate() ObjectAItem is null.");
            return false;
        }
        if (!this.zat.dwj()) {
            nhv.aav(5, zaz, "validate() ObjectAItem is invalid.");
            return false;
        }
        if (this.zam == null) {
            nhv.aav(5, zaz, "validate() ObjectBInventoryGUID is null.");
            return false;
        }
        if (this.zan == null) {
            nhv.aav(5, zaz, "validate() ObjectBContainerItemGUID is null.");
            return false;
        }
        if (this.zau == null) {
            nhv.aav(5, zaz, "validate() ObjectBItemGUID is null.");
            return false;
        }
        if (this.zat.GUID.equals(this.zau)) {
            nhv.aav(5, zaz, "validate() ObjectAItem.GUID == ObjectBItemGUID.");
            return false;
        }
        if (this.zat.gdu <= 0) {
            nhv.aav(5, zaz, "validate() ObjectAItem.ItemResourceType is invalid.");
            return false;
        }
        if (!this.zaj.equals(this.zam) && !this.zat.jnf()) {
            nhv.aav(5, zaz, "validate() ObjectAItem is invalid.");
            return false;
        }
        return true;
    }
}

