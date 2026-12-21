// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class cgr {
    public crg ozc = null;

    cgr() {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFClanStoneInfo: ");
        stringBuilder.append("CityName: ");
        stringBuilder.append(this.ozc.dxa());
        stringBuilder.append(" GUID=");
        stringBuilder.append(this.ozc.getGUID());
        stringBuilder.append(" CityPos: ");
        stringBuilder.append(this.ozc.dxc());
        stringBuilder.append(" CityRadi: ");
        stringBuilder.append(this.ozc.dxb());
        return stringBuilder.toString();
    }
}

