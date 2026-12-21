// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderboxAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class dvv
extends dvk
implements cgj {
    public static final int zst = 1;
    public static final int zsu = 2;
    SFSpecialEffectRenderboxAtom zsv;
    SFSpecialEffectAudio2DAtom ccev;
    private boolean zsw = false;
    private float zsx = 1.0f;
    private static final float cjwc = 8.0f;
    private static final float cjwd = 10.0f;
    private static final float cjwe = 4.0f;
    private static final float cjwf = 0.1f;
    private float cjwh = 0.0f;
    private float cjwi = 0.0f;
    private double cjwj = -1.0;
    private double cjwk = -1.0;
    private int cjwl = -1;
    private long cjwm = Long.MIN_VALUE;
    private boolean cjwn = false;
    float zsy = 20.0f;
    float zsz = 20.0f;
    int zta = 225;
    int ztb = 1125;
    float ztc = 0.1f;
    float ztd = 0.5f;
    float zte = -3.5f;
    float ztf = -4.8f;
    float ztg = 0.1f;
    float zth = 2.0f;
    float zti = 0.1f;
    float ztj = 1.1f;

    public dvv() {
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN;
        this.ObjectType = 87;
    }

    @Override
    public void initialize() {
        if (SFDarkfallConfig.sam()) {
            this.znf = 2;
            this.zsw = true;
            this.juy();
        }
        super.initialize();
    }

    private void jux() {
        assert (this.zsv != null);
        if (this.zsv == null) {
            return;
        }
        this.zsv.setTextureRepeat(new SFVector2(1.0f, nhd.lerp(this.zsy, this.zsz, this.zsx)));
        this.zsv.setTextureScale(new SFVector2(0.18f, nhd.lerp(this.ztc, this.ztd, this.zsx)));
        this.zsv.setTextureScrollSpeed(new SFVector2(0.0f, nhd.lerp(this.zte, this.ztf, this.zsx)));
        this.zsv.setMaxParticleSwingFrequency(nhd.lerp(this.zti, this.ztj, this.zsx));
        this.zsv.setMaxParticleSwingRadius(nhd.lerp(this.ztg, this.zth, this.zsx));
        this.cjwl = -1;
        this.vvo();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.znf != 0) {
            this.juy();
        }
        this.adf(sFGameTime);
    }

    private void adf(SFGameTime sFGameTime) {
        if (this.zsv == null) {
            return;
        }
        double d = sFGameTime.TotalTime;
        if (this.cjwj < 0.0) {
            this.cjwj = d;
        }
        float f = (float)(d - this.cjwj);
        this.cjwj = d;
        if (this.cjwh != this.cjwi) {
            float f2 = this.cjwi > this.cjwh ? f / 8.0f : -f / 10.0f;
            this.cjwh = nhd.aax(this.cjwh + f2, 0.0f, 1.0f);
            this.vvo();
        }
        if (this.cjwi == 0.0f && this.cjwh == 0.0f) {
            if (this.cjwk < 0.0) {
                this.cjwk = d;
            } else if (d - this.cjwk >= 4.0) {
                this.vvp();
            }
        } else {
            this.cjwk = -1.0;
        }
    }

    private void vvo() {
        long l;
        if (this.zsv == null) {
            return;
        }
        int n = Math.round((float)nhd.aad(this.zta, this.ztb, this.zsx) * this.cjwh);
        if (n != this.cjwl) {
            this.zsv.setNumberOfRays(n);
            this.cjwl = n;
        }
        if (this.ccev != null && (l = dvv.bem(this.cjwh)) != this.cjwm) {
            this.ccev.sendVolumeDirect(l);
            this.cjwm = l;
        }
    }

    private void vvp() {
        if (this.ccev != null) {
            this.ccev.stopAudio();
            this.MessageDelegator.aoi(this.ccev.getGUID());
            this.ccev = null;
        }
        if (this.zsv != null) {
            this.MessageDelegator.aoi(this.zsv.getGUID());
            this.zsv = null;
        }
        this.cjwh = 0.0f;
        this.cjwi = 0.0f;
        this.cjwj = -1.0;
        this.cjwk = -1.0;
        this.cjwl = -1;
        this.cjwm = Long.MIN_VALUE;
        if (this.cjwn) {
            this.MessageDelegator.aoi(this.getGUID());
        }
    }

    public void juy() {
        if (this.znf == 0) {
            return;
        }
        if ((this.znf & 2) != 0) {
            if (this.zsw) {
                if (this.zsv != null) {
                    this.cjwi = 1.0f;
                    this.cjwk = -1.0;
                    this.znf = 0;
                    return;
                }
                this.zsv = new SFSpecialEffectRenderboxAtom();
                this.zsv.setGUID(this.MessageDelegator.kbu());
                this.zsv.setRenderBoxUsageType(0);
                this.zsv.setMainTexture("sfx_rain_drip_04.dds");
                this.zsv.setImpactTexture("sfx_rain_splash_03.dds");
                this.zsv.setUseImpact(true);
                this.zsv.setMainColor(new SFColorRGBA(0.572f, 0.5764f, 0.61567f));
                this.zsv.setStartingDirection(new SFVector3(0.0f, -1.0f, 0.0f));
                this.zsv.setUseWindInfluence(false);
                this.zsv.setMaxWindLerp(0.5f);
                this.zsv.setTextureRepeat(new SFVector2(1.0f, 10.0f));
                this.zsv.setNumberOfRays(3000);
                this.zsv.setTextureScale(new SFVector2(0.18f, 0.5f));
                this.zsv.setTextureScrollSpeed(new SFVector2(0.0f, -6.0f));
                this.zsv.setMaxParticleSwingFrequency(1.0f);
                this.zsv.setMaxParticleSwingRadius(5.1f);
                this.zsv.setImpactLifeTime(3.0f);
                this.zsv.setImpactTextureStartScale(new SFVector2(0.1f, 0.1f));
                this.zsv.setImpactTextureEndScale(new SFVector2(0.25f, 0.25f));
                this.zsv.setOffsetValues(new SFVector3(30.0f, 50.0f, 30.0f));
                this.zsv.setImpactStartColor(SFColorRGBA.BRIGHT_WHITE);
                this.zsv.setImpactEndColor(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
                this.zsv.setUpdateAllLinesEveryFrame(false);
                this.zsv.setPosition(new SFVector3());
                this.zsv.setUseCollisionTest(true);
                this.zsv.setNumParticlesPerLine(1);
                this.zsv.setAttachToCamera(true);
                this.cjwh = 0.1f;
                this.cjwi = 1.0f;
                this.cjwj = -1.0;
                this.cjwk = -1.0;
                this.cjwl = -1;
                this.cjwm = Long.MIN_VALUE;
                this.jux();
                this.MessageDelegator.aaa(this.zsv);
                if (this.ccev == null) {
                    this.ccev = (SFSpecialEffectAudio2DAtom)new SFSpecialEffectAtomFactory().createSpecialEffectAtom(3);
                    this.ccev.setGUID(this.MessageDelegator.kbu());
                    this.ccev.setXMLFileName("/audio/df_weather_rain.xml");
                    this.ccev.setLooping(true);
                    this.ccev.setPlaying(false);
                    this.ccev.setEnableModifyVolume(true);
                    this.ccev.setVolume(dvv.bem(this.cjwh));
                    this.MessageDelegator.aaa(this.ccev);
                }
            } else if (this.zsv != null) {
                this.cjwi = 0.0f;
            }
        }
        if ((this.znf & 4) != 0) {
            // empty if block
        }
        this.znf = 0;
    }

    @Override
    public void cleanUp() {
        if (this.zsv != null) {
            this.MessageDelegator.aoi(this.zsv.getGUID());
        }
        if (this.ccev != null) {
            this.ccev.stopAudio();
            this.MessageDelegator.aoi(this.ccev.getGUID());
            this.ccev = null;
        }
        super.cleanUp();
    }

    public SFSpecialEffectRenderboxAtom juz() {
        return this.zsv;
    }

    @Override
    public Object aqk(int n) {
        switch (n) {
            case 1: {
                return this.zsw;
            }
            case 2: {
                return Float.valueOf(this.zsx);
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
                this.att((Boolean)object);
                break;
            }
            case 2: {
                this.apv(((Float)object).floatValue());
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n);
                assert (false);
                break;
            }
        }
    }

    public boolean jva() {
        return this.zsw;
    }

    public void att(boolean bl) {
        this.znf |= 2;
        this.zsw = bl;
    }

    public void bum(boolean bl) {
        this.cjwn = bl;
    }

    public void apv(float f) {
        f = nhd.aax(f, 0.0f, 1.0f);
        this.znf |= 4;
        this.zsx = f;
        if (this.zsv != null) {
            this.jux();
        }
    }
}

