// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderboxAtom;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class dvw
extends dvk
implements cgj {
    public static final int ztl = 1;
    public static final int ztm = 2;
    SFSpecialEffectRenderboxAtom zsv;
    private boolean ztn;
    private float zto = 0.0f;
    private static final float cjwo = 8.0f;
    private static final float cjwp = 10.0f;
    private static final float cjwq = 6.0f;
    private static final float cjwr = 0.1f;
    private static final int cjws = 300;
    private float cjwh = 0.0f;
    private float cjwi = 0.0f;
    private double cjwj = -1.0;
    private double cjwk = -1.0;
    private int cjwl = -1;
    private boolean cjwn = false;
    float ztp = 0.14f;
    float ztq = 0.18f;
    float zti = 0.2f;
    float ztj = 0.4f;
    int ztr = 8;
    int zts = 20;
    float ztg = 5.0f;
    float zth = 7.0f;

    public dvw() {
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SNOW;
        this.ObjectType = 88;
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
            } else if (d - this.cjwk >= 6.0) {
                this.vvq();
            }
        } else {
            this.cjwk = -1.0;
        }
    }

    private void vvo() {
        if (this.zsv == null) {
            return;
        }
        int n = Math.round(300.0f * this.cjwh);
        if (n != this.cjwl) {
            this.zsv.setNumberOfRays(n);
            this.cjwl = n;
        }
    }

    private void vvq() {
        if (this.zsv != null) {
            this.MessageDelegator.aoi(this.zsv.getGUID());
            this.zsv = null;
        }
        this.cjwh = 0.0f;
        this.cjwi = 0.0f;
        this.cjwj = -1.0;
        this.cjwk = -1.0;
        this.cjwl = -1;
        if (this.cjwn) {
            this.MessageDelegator.aoi(this.getGUID());
        }
    }

    private void jux() {
        this.zsv.setTextureScale(new SFVector2(nhd.lerp(this.ztp, this.ztq, this.zto), nhd.lerp(this.ztp, this.ztq, this.zto)));
        this.zsv.setMaxParticleSwingFrequency(nhd.lerp(this.zti, this.ztj, this.zto));
        this.zsv.setNumParticlesPerLine(nhd.aad(this.ztr, this.zts, this.zto));
        this.zsv.setMaxParticleSwingRadius(nhd.lerp(this.ztg, this.zth, this.zto));
    }

    public void juy() {
        if (this.znf == 0) {
            return;
        }
        if ((this.znf & 2) != 0) {
            if (this.ztn) {
                if (this.zsv != null) {
                    this.cjwi = 1.0f;
                    this.cjwk = -1.0;
                    this.znf = 0;
                    return;
                }
                this.jvb();
                this.cjwh = 0.1f;
                this.cjwi = 1.0f;
                this.cjwj = -1.0;
                this.cjwk = -1.0;
                this.cjwl = -1;
                this.vvo();
                this.jux();
                this.MessageDelegator.aaa(this.zsv);
            } else if (this.zsv != null) {
                this.cjwi = 0.0f;
            }
        }
        if ((this.znf & 4) != 0) {
            // empty if block
        }
        this.znf = 0;
    }

    private void jvb() {
        this.zsv = new SFSpecialEffectRenderboxAtom();
        this.zsv.setGUID(this.MessageDelegator.kbu());
        this.zsv.setRenderBoxUsageType(1);
        this.zsv.setMainTexture("sfx_snow_flake_01.dds");
        this.zsv.setNumberOfRays(300);
        this.zsv.setUseImpact(false);
        this.zsv.setMainColor(SFColorRGBA.BRIGHT_WHITE);
        this.zsv.setStartingDirection(new SFVector3(0.0f, -1.0f, 0.0f));
        this.zsv.setUseWindInfluence(false);
        this.zsv.setMaxWindLerp(0.5f);
        this.zsv.setOffsetValues(new SFVector3(20.0f, 30.0f, 20.0f));
        this.zsv.setTextureRepeat(new SFVector2(1.0f, 1.0f));
        this.zsv.setTextureScale(new SFVector2(0.2f, 0.2f));
        this.zsv.setTextureScrollSpeed(new SFVector2(0.4f, -0.01f));
        this.zsv.setUpdateAllLinesEveryFrame(false);
        this.zsv.setPosition(new SFVector3());
        this.zsv.setUseCollisionTest(true);
        this.zsv.setMaxParticleSwingFrequency(0.5f);
        this.zsv.setNumParticlesPerLine(20);
        this.zsv.setMaxParticleSwingRadius(10.1f);
        this.zsv.setAttachToCamera(true);
    }

    @Override
    public void cleanUp() {
        if (this.zsv != null) {
            this.MessageDelegator.aoi(this.zsv.getGUID());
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
                return this.ztn;
            }
            case 2: {
                return Float.valueOf(this.zto);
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
                this.atu((Boolean)object);
                break;
            }
            case 2: {
                this.apw(((Float)object).floatValue());
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n);
                assert (false);
                break;
            }
        }
    }

    public void atu(boolean bl) {
        this.znf |= 2;
        this.ztn = bl;
    }

    public void bum(boolean bl) {
        this.cjwn = bl;
    }

    public void apw(float f) {
        f = nhd.aax(f, 0.0f, 1.0f);
        this.znf |= 4;
        this.zto = f;
        if (this.zsv != null) {
            this.jux();
        }
    }

    public final boolean jvc() {
        return this.ztn;
    }

    public final float jvd() {
        return this.zto;
    }
}

