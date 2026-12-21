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

public class iua
extends dt
implements lct {
    public static final int jhr = 1;
    public static final int jhs = 2;
    SFSpecialEffectRenderboxAtom faz;
    private boolean jht = false;
    private float jhu = 1.0f;
    float jhv = 8.0f;
    float jhw = 8.0f;
    int jhx = 100;
    int jhy = 500;
    float jhz = 0.1f;
    float jhA = 0.5f;
    float jhB = -1.8f;
    float jhC = -2.7f;
    float faI = 0.1f;
    float faJ = 2.0f;
    float faE = 0.1f;
    float faF = 1.1f;

    public iua() {
        this.gg = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_RAIN;
        this.ObjectType = 87;
    }

    @Override
    public void initialize() {
        if (hip.bqE()) {
            this.ge = 2;
            this.jht = true;
            this.ayf();
        }
        super.initialize();
    }

    private void aye() {
        assert (this.faz != null);
        if (this.faz == null) {
            return;
        }
        this.faz.setTextureRepeat(new SFVector2(1.0f, izc.lerp(this.jhv, this.jhw, this.jhu)));
        this.faz.setNumberOfRays(izc.e(this.jhx, this.jhy, this.jhu));
        this.faz.setTextureScale(new SFVector2(0.18f, izc.lerp(this.jhz, this.jhA, this.jhu)));
        this.faz.setTextureScrollSpeed(new SFVector2(0.0f, izc.lerp(this.jhB, this.jhC, this.jhu)));
        this.faz.setMaxParticleSwingFrequency(izc.lerp(this.faE, this.faF, this.jhu));
        this.faz.setMaxParticleSwingRadius(izc.lerp(this.faI, this.faJ, this.jhu));
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ge != 0) {
            this.ayf();
        }
    }

    public void ayf() {
        if (this.ge == 0) {
            return;
        }
        if ((this.ge & 2) != 0) {
            if (this.jht) {
                if (this.faz != null) {
                    return;
                }
                this.faz = new SFSpecialEffectRenderboxAtom();
                this.faz.setGUID(this.MessageDelegator.DT());
                this.faz.setRenderBoxUsageType(0);
                this.faz.setMainTexture("sfx_rain_drip_04.dds");
                this.faz.setImpactTexture("sfx_rain_splash_03.dds");
                this.faz.setUseImpact(true);
                this.faz.setMainColor(new SFColorRGBA(0.572f, 0.5764f, 0.61567f));
                this.faz.setStartingDirection(new SFVector3(0.0f, -1.0f, 0.0f));
                this.faz.setUseWindInfluence(false);
                this.faz.setMaxWindLerp(0.5f);
                this.faz.setTextureRepeat(new SFVector2(1.0f, 10.0f));
                this.faz.setNumberOfRays(3000);
                this.faz.setTextureScale(new SFVector2(0.18f, 0.5f));
                this.faz.setTextureScrollSpeed(new SFVector2(0.0f, -6.0f));
                this.faz.setMaxParticleSwingFrequency(1.0f);
                this.faz.setMaxParticleSwingRadius(5.1f);
                this.faz.setImpactLifeTime(3.0f);
                this.faz.setImpactTextureStartScale(new SFVector2(0.1f, 0.1f));
                this.faz.setImpactTextureEndScale(new SFVector2(0.25f, 0.25f));
                this.faz.setOffsetValues(new SFVector3(20.0f, 50.0f, 20.0f));
                this.faz.setImpactStartColor(SFColorRGBA.BRIGHT_WHITE);
                this.faz.setImpactEndColor(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
                this.faz.setUpdateAllLinesEveryFrame(false);
                this.faz.setPosition(new SFVector3());
                this.faz.setUseCollisionTest(true);
                this.faz.setNumParticlesPerLine(1);
                this.faz.setAttachToCamera(true);
                this.aye();
                this.MessageDelegator.a(this.faz);
            } else {
                if (this.faz == null) {
                    return;
                }
                this.MessageDelegator.bv(this.faz.getGUID());
                this.faz = null;
            }
        }
        if ((this.ge & 4) != 0) {
            // empty if block
        }
        this.ge = 0;
    }

    @Override
    public void cleanUp() {
        if (this.faz != null) {
            this.MessageDelegator.bv(this.faz.getGUID());
        }
        super.cleanUp();
    }

    public SFSpecialEffectRenderboxAtom ayh() {
        return this.faz;
    }

    @Override
    public Object C(int n2) {
        switch (n2) {
            case 1: {
                return this.jht;
            }
            case 2: {
                return Float.valueOf(this.jhu);
            }
        }
        dkh.c(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n2);
        assert (false);
        return null;
    }

    @Override
    public void a(int n2, Object object) {
        switch (n2) {
            case 1: {
                this.mt((Boolean)object);
                break;
            }
            case 2: {
                this.iq(((Float)object).floatValue());
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n2);
                assert (false);
                break;
            }
        }
    }

    public boolean bKh() {
        return this.jht;
    }

    public void mt(boolean bl2) {
        this.ge |= 2;
        this.jht = bl2;
    }

    public void iq(float f2) {
        f2 = izc.r(f2, 0.0f, 1.0f);
        this.ge |= 4;
        this.jhu = f2;
        if (this.faz != null) {
            this.aye();
        }
    }
}

