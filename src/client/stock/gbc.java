// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gbc
extends gba {
    public static final int airl = 1;
    public static final int airm = 2;
    public static final int airn = 3;
    public int agbd = 0;
    public int gsl = 0;
    public int hjo = 0;
    public SFVector3 SourcePosition = null;
    public SFGUID nla = null;
    public SFGUID dho = null;
    public int ResourceType = 0;
    public SFVector3 TargetPosition = null;
    public float SkillLevel = 0.0f;
    private int ahuj = 0;

    gbc() {
        super(14081);
    }

    public SFSkillConstants$HitLocationTypes lbs() {
        return SFSkillConstants$HitLocationTypes.getHitLocationType(this.ahuj);
    }

    public void aaa(SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        this.ahuj = sFSkillConstants$HitLocationTypes.ordinal();
    }
}

