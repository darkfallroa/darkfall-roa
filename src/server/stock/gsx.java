// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFVector3;

public class gsx
extends ayz {
    public float IZ = 0.0f;
    public float Magnitude = 0.0f;
    public double Duration = 0.0;
    public float hFe = 0.0f;
    private int hFf = 0;
    public int hQ = 0;
    public int EffectType = 0;
    public int dYi = 0;
    public int dva = 0;
    public int dvb = 0;
    public double EffectDuration = 0.0;
    public int[] hFg = null;
    public boolean Ja = false;
    public SFVector3 SourcePosition = null;

    gsx() {
        super(9227);
    }

    gsx(int n2) {
        super(n2);
    }

    public final SFSkillConstants$HitLocationTypes bjk() {
        return SFSkillConstants$HitLocationTypes.getHitLocationType(this.hFf);
    }

    public final void a(SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        this.hFf = sFSkillConstants$HitLocationTypes.ordinal();
    }
}

