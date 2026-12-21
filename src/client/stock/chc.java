// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class chc {
    public crm pag = null;

    chc() {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMinorStoneInfo: GUID=");
        stringBuilder.append(this.pag.getGUID());
        return stringBuilder.toString();
    }
}

