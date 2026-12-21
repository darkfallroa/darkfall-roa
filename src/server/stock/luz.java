// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class luz
extends dmg {
    public static final int lzc = 1;
    public static final int lzd = 2;
    public static final int lze = 3;
    public int aKM = 0;
    public int Jb = 0;
    public int hQ = 0;
    public SFVector3 SourcePosition = null;
    public SFGUID aau = null;
    public SFGUID bp = null;
    public int ResourceType = 0;
    public SFVector3 TargetPosition = null;
    public float SkillLevel = 0.0f;
    private int hFf = 0;

    luz() {
        super(14081);
    }

    public SFSkillConstants$HitLocationTypes bjk() {
        return SFSkillConstants$HitLocationTypes.getHitLocationType(this.hFf);
    }

    public void a(SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        this.hFf = sFSkillConstants$HitLocationTypes.ordinal();
    }
}

