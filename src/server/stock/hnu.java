// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hnu
extends all {
    public SFGUID GUID = null;
    public int SkillType = 0;
    public float SkillLevel = 0.0f;
    public float oM = 0.0f;

    public hnu() {
        super(33);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        hnu hnu2 = (hnu)enm2;
        hnu2.GUID = this.GUID;
        hnu2.SkillType = this.SkillType;
        hnu2.SkillLevel = this.SkillLevel;
        hnu2.oM = this.oM;
    }
}

