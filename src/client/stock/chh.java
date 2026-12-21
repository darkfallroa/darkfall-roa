// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class chh {
    public cuv pch = null;
    public SFGUID drz = null;
    public boolean pci = false;

    chh() {
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPlayerInfo: Player=");
        stringBuilder.append(this.pch.getGUID());
        stringBuilder.append(" TitleCollectionGUID=");
        stringBuilder.append(this.drz);
        stringBuilder.append(" ClanMember=");
        stringBuilder.append(this.pci);
        return stringBuilder.toString();
    }
}

