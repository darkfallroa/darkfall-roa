// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class hrz {
    public dll ivI = null;
    public SFGUID boW = null;
    public boolean ivJ = false;

    hrz() {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPlayerInfo: Player=");
        stringBuilder.append(this.ivI.getGUID());
        stringBuilder.append(" TitleCollectionGUID=");
        stringBuilder.append(this.boW);
        stringBuilder.append(" ClanMember=");
        stringBuilder.append(this.ivJ);
        return stringBuilder.toString();
    }
}

