// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eec
extends jno {
    public boolean fgl = false;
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

    public final eec aAX() {
        assert (this.GUID != null);
        eec eec2 = new eec();
        eec2.GUID = this.GUID;
        eec2.ResourceType = this.ResourceType;
        eec2.fgl = this.fgl;
        eec2.fgm = this.fgm;
        return eec2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFApparelItem: GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' HasPaperdollItem=");
        stringBuilder.append(this.fgl);
        return stringBuilder.toString();
    }
}

