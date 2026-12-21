// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class det {
    public final int vjt;
    public final int vju;

    public det(int n, int n2) {
        this.vjt = n;
        this.vju = n2;
    }

    public final String igv() {
        return SFGamelogicInfo.sby().dww(this.vjt);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceVendorInfo: Resource='");
        stringBuilder.append(this.igv());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.vju);
        return stringBuilder.toString();
    }
}

