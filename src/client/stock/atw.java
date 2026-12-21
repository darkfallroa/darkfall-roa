// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class atw
extends atj {
    public SFGUID GUID = null;
    public int SkillType = 0;
    public float SkillLevel = 0.0f;
    public float gpi = 0.0f;

    public atw() {
        super(33);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        atw atw2 = (atw)asq2;
        atw2.GUID = this.GUID;
        atw2.SkillType = this.SkillType;
        atw2.SkillLevel = this.SkillLevel;
        atw2.gpi = this.gpi;
    }
}

