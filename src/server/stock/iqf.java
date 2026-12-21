// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iqf {
    public kyt jdO = null;

    iqf() {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFClanStoneInfo: ");
        stringBuilder.append("CityName: ");
        stringBuilder.append(this.jdO.pe());
        stringBuilder.append(" GUID=");
        stringBuilder.append(this.jdO.getGUID());
        stringBuilder.append(" CityPos: ");
        stringBuilder.append(this.jdO.zl());
        stringBuilder.append(" CityRadi: ");
        stringBuilder.append(this.jdO.zn());
        return stringBuilder.toString();
    }
}

