// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fnp
extends foo {
    public float xsw = 0.0f;
    public float Magnitude = 0.0f;
    public double Duration = 0.0;
    public float ahui = 0.0f;
    private int ahuj = 0;
    public int hjo = 0;
    public int EffectType = 0;
    public int ahuk = 0;
    public float cmae = 0.0f;
    public int cmaf = 0;
    public int hji = 0;
    public int xku = 0;
    public double EffectDuration = 0.0;
    public int gsl = 0;
    public int[] ahul = null;
    public float[] ahum = null;
    public int[] ahun = null;
    public float ahuo = 0.0f;
    public boolean xsx = false;
    public boolean xsy = false;
    public SFVector3 SourcePosition = null;
    public SFVector3 TargetPosition = null;
    public SFGUID njt = null;
    public SFGUID pey = null;
    public SFGUID xsz = null;

    fnp() {
        super(9227);
    }

    fnp(int n) {
        super(n);
    }

    public final SFSkillConstants$HitLocationTypes lbs() {
        return SFSkillConstants$HitLocationTypes.getHitLocationType(this.ahuj);
    }

    public final void aaa(SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes) {
        this.ahuj = sFSkillConstants$HitLocationTypes.ordinal();
    }
}

