// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class bwf {
    public SFGUID njy;
    public SFVector3 Position;
    public int ResourceType;
    public SFSkillConstants$HitLocationTypes njz;

    public bwf(bwe bwe2, SFGUID sFGUID, SFVector3 sFVector3, int n, SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        this.njy = sFGUID;
        this.Position = sFVector3;
        this.ResourceType = n;
        this.njz = sFSkillConstants$HitLocationTypes;
    }
}

