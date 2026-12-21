// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class ccq
extends ceh {
    private int ResourceType = 0;
    private int gjm = 0;
    private SFGUID dny = null;
    private int oha = 0;

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public SFGUID bel() {
        return this.dny;
    }

    public void aen(SFGUID sFGUID) {
        this.dny = sFGUID;
    }

    public int fln() {
        return this.oha;
    }

    public void bbl(int n) {
        this.oha = n;
    }

    @Override
    public ceh flo() {
        return null;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dny);
        stringBuilder.append(" MinimumQuantityRequiredForNotification=");
        stringBuilder.append(this.oha);
        return stringBuilder.toString();
    }
}

