// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderboxAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class pze
extends dvk
implements cgj {
    public static final int ccew = 1;
    public static final int ccex = 2;
    SFSpecialEffectRenderboxAtom zsv;
    SFSpecialEffectAudio2DAtom ccey;
    private boolean ccez;
    private float ccfa = 0.0f;
    private static final float clqm = 8.0f;
    private static final float clqn = 10.0f;
    private static final float clqo = 0.1f;
    private float clqp = 0.0f;
    private float clqq = 0.0f;
    private double clqr = -1.0;
    private long cjwm = Long.MIN_VALUE;
    float ztp = 0.045f;
    float ztq = 0.075f;
    float zti = 1.2f;
    float ztj = 2.2f;
    int ztr = 4;
    int zts = 30;
    float ztg = 9.0f;
    float zth = 13.0f;

    public pze() {
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SAND;
        this.ObjectType = 162;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.znf != 0) {
            this.juy();
        }
        this.adj(sFGameTime);
    }

    private void adj(SFGameTime sFGameTime) {
        if (this.ccey == null) {
            return;
        }
        double d = sFGameTime.TotalTime;
        if (this.clqr < 0.0) {
            this.clqr = d;
        }
        float f = (float)(d - this.clqr);
        this.clqr = d;
        if (this.clqp != this.clqq) {
            float f2 = this.clqq > this.clqp ? f / 8.0f : -f / 10.0f;
            this.clqp = nhd.aax(this.clqp + f2, 0.0f, 1.0f);
            long l = pze.bem(this.clqp);
            if (l != this.cjwm) {
                this.ccey.sendVolumeDirect(l);
                this.cjwm = l;
            }
        }
        if (this.clqq == 0.0f && this.clqp == 0.0f) {
            this.whg();
        }
    }

    private void whg() {
        if (this.ccey == null) {
            return;
        }
        this.ccey.stopAudio();
        this.MessageDelegator.aoi(this.ccey.getGUID());
        this.ccey = null;
        this.clqr = -1.0;
        this.cjwm = Long.MIN_VALUE;
    }

    private void jux() {
        this.zsv.setTextureScale(new SFVector2(nhd.lerp(this.ztp, this.ztq, this.ccfa), nhd.lerp(this.ztp, this.ztq, this.ccfa)));
        this.zsv.setMaxParticleSwingFrequency(nhd.lerp(this.zti, this.ztj, this.ccfa));
        this.zsv.setNumParticlesPerLine(nhd.aad(this.ztr, this.zts, this.ccfa));
        this.zsv.setMaxParticleSwingRadius(nhd.lerp(this.ztg, this.zth, this.ccfa));
    }

    public void juy() {
        if (this.znf == 0) {
            return;
        }
        if ((this.znf & 2) != 0) {
            if (this.ccez) {
                this.clqq = 1.0f;
                if (this.zsv != null) {
                    return;
                }
                this.ujw();
                this.jux();
                this.MessageDelegator.aaa(this.zsv);
                if (this.ccey == null) {
                    this.ccey = (SFSpecialEffectAudio2DAtom)new SFSpecialEffectAtomFactory().createSpecialEffectAtom(3);
                    this.ccey.setGUID(this.MessageDelegator.kbu());
                    this.ccey.setXMLFileName("/audio/df_weather_sandstorm.xml");
                    this.ccey.setLooping(true);
                    this.ccey.setPlaying(false);
                    this.ccey.setEnableModifyVolume(true);
                    this.clqp = 0.1f;
                    this.clqr = -1.0;
                    this.cjwm = pze.bem(this.clqp);
                    this.ccey.setVolume(this.cjwm);
                    this.MessageDelegator.aaa(this.ccey);
                }
            } else {
                this.clqq = 0.0f;
                if (this.zsv == null) {
                    return;
                }
                this.MessageDelegator.aoi(this.zsv.getGUID());
                this.zsv = null;
            }
        }
        if ((this.znf & 4) != 0) {
            // empty if block
        }
        this.znf = 0;
    }

    private void ujw() {
        this.zsv = new SFSpecialEffectRenderboxAtom();
        this.zsv.setGUID(this.MessageDelegator.kbu());
        this.zsv.setRenderBoxUsageType(1);
        this.zsv.setMainTexture("sfx_sandstorm_01.dds");
        this.zsv.setNumberOfRays(2500);
        this.zsv.setUseImpact(false);
        this.zsv.setMainColor(new SFColorRGBA(0.72f, 0.55f, 0.33f, 1.0f));
        this.zsv.setStartingDirection(new SFVector3(0.4f, -0.85f, 0.1f));
        this.zsv.setUseWindInfluence(false);
        this.zsv.setMaxWindLerp(0.5f);
        this.zsv.setOffsetValues(new SFVector3(20.0f, 30.0f, 20.0f));
        this.zsv.setTextureRepeat(new SFVector2(1.0f, 1.0f));
        this.zsv.setTextureScale(new SFVector2(0.05f, 0.05f));
        this.zsv.setTextureScrollSpeed(new SFVector2(0.8f, -0.02f));
        this.zsv.setUpdateAllLinesEveryFrame(false);
        this.zsv.setPosition(new SFVector3());
        this.zsv.setUseCollisionTest(true);
        this.zsv.setMaxParticleSwingFrequency(2.0f);
        this.zsv.setNumParticlesPerLine(30);
        this.zsv.setMaxParticleSwingRadius(13.0f);
        this.zsv.setAttachToCamera(true);
    }

    @Override
    public void cleanUp() {
        if (this.zsv != null) {
            this.MessageDelegator.aoi(this.zsv.getGUID());
        }
        this.whg();
        super.cleanUp();
    }

    public SFSpecialEffectRenderboxAtom juz() {
        return this.zsv;
    }

    @Override
    public Object aqk(int n) {
        switch (n) {
            case 1: {
                return this.ccez;
            }
            case 2: {
                return Float.valueOf(this.ccfa);
            }
        }
        nhv.aav(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n);
        assert (false);
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
        switch (n) {
            case 1: {
                this.bsz((Boolean)object);
                break;
            }
            case 2: {
                this.bcd(((Float)object).floatValue());
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n);
                assert (false);
                break;
            }
        }
    }

    public void bsz(boolean bl) {
        this.znf |= 2;
        this.ccez = bl;
    }

    public void bcd(float f) {
        f = nhd.aax(f, 0.0f, 1.0f);
        this.znf |= 4;
        this.ccfa = f;
        if (this.zsv != null) {
            this.jux();
        }
    }

    public final boolean ujx() {
        return this.ccez;
    }

    public final float ujy() {
        return this.ccfa;
    }
}

