// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kfq
extends jno {
    public boolean cRu = false;
    public float fgm = 0.0f;
    private kxp fgn = null;

    @Override
    public final kxp aAV() {
        return this.fgn;
    }

    public final void aAW() {
        assert (this.fgn == null);
        this.fgn = new kxp();
    }

    public kfq bZs() {
        kfq kfq2 = new kfq();
        kfq2.GUID = this.GUID;
        kfq2.ResourceType = this.ResourceType;
        kfq2.cRu = this.cRu;
        kfq2.fgm = this.fgm;
        return kfq2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWeaponItem: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Sheathed=");
        stringBuilder.append(this.cRu);
        return stringBuilder.toString();
    }
}

